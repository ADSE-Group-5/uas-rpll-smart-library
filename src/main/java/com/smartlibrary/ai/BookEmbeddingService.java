package com.smartlibrary.ai;

import com.smartlibrary.entity.Book;
import com.smartlibrary.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookEmbeddingService {

    private static final Logger log = LoggerFactory.getLogger(BookEmbeddingService.class);

    private final BookRepository bookRepository;
    private final VectorStore vectorStore;

    public void embedAllBooks() {
        List<Book> books = bookRepository.findAll();
        log.info("Memulai embedding untuk {} buku...", books.size());

        List<Document> documents = books.stream()
                .map(book -> {
                    String content = String.format(
                            "Judul: %s. Penulis: %s. Kategori: %s. Tahun Terbit: %d. Penerbit: %s. Sinopsis: %s",
                            book.getTitle(),
                            book.getAuthor(),
                            book.getCategory().getName(),
                            book.getPublishedYear(),
                            book.getPublisher(),
                            book.getSynopsis()
                    );
                    return new Document(content, Map.of(
                            "bookId", book.getId().toString(),
                            "title", book.getTitle(),
                            "author", book.getAuthor(),
                            "category", book.getCategory().getName(),
                            "type", "book"
                    ));
                })
                .collect(Collectors.toList());

        vectorStore.add(documents);
        log.info("Berhasil meng-embed {} buku ke VectorStore.", documents.size());
    }

    public List<Document> searchSimilarBooks(String query, int topK) {
        return vectorStore.similaritySearch(
                org.springframework.ai.vectorstore.SearchRequest.builder()
                        .query(query)
                        .topK(topK)
                        .similarityThreshold(0.25)
                        .filterExpression("type == 'book'")
                        .build()
        );
    }
}
