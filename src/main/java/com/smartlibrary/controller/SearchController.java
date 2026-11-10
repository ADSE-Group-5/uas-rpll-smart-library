package com.smartlibrary.controller;

import com.smartlibrary.ai.BookEmbeddingService;
import com.smartlibrary.entity.Book;
import com.smartlibrary.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("/search")
public class SearchController {

    private final BookEmbeddingService bookEmbeddingService;
    private final BookService bookService;

    @GetMapping
    public String searchPage() {
        return "search";
    }

    @PostMapping("/semantic")
    @ResponseBody
    public List<Map<String, Object>> semanticSearch(@RequestBody Map<String, String> request) {
        String query = request.get("query");
        int topK = Integer.parseInt(request.getOrDefault("topK", "5"));

        List<Document> results = bookEmbeddingService.searchSimilarBooks(query, topK);

        return results.stream()
                .map(doc -> Map.<String, Object>of(
                        "content", doc.getText(),
                        "metadata", doc.getMetadata(),
                        "score", doc.getScore() != null ? doc.getScore() : 0.0
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/keyword")
    @ResponseBody
    public List<Map<String, Object>> keywordSearch(@RequestParam String keyword) {
        List<Book> books = bookService.search(keyword);

        return books.stream()
                .map(book -> Map.<String, Object>of(
                        "id", book.getId(),
                        "title", book.getTitle(),
                        "author", book.getAuthor(),
                        "category", book.getCategory().getName(),
                        "available", book.getAvailableCopies(),
                        "synopsis", book.getSynopsis() != null ? book.getSynopsis() : ""
                ))
                .collect(Collectors.toList());
    }
}
