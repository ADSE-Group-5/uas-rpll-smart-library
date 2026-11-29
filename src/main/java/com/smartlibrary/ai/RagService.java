package com.smartlibrary.ai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private static final Logger log = LoggerFactory.getLogger(RagService.class);

    private final VectorStore vectorStore;
    private final Resource libraryRulesResource;

    public RagService(VectorStore vectorStore,
                      @Value("classpath:documents/tata-tertib-perpustakaan.txt") Resource libraryRulesResource) {
        this.vectorStore = vectorStore;
        this.libraryRulesResource = libraryRulesResource;
    }

    public void ingestLibraryRules() {
        log.info("Memulai ingesti dokumen tata tertib perpustakaan...");

        TextReader textReader = new TextReader(libraryRulesResource);
        textReader.getCustomMetadata().put("type", "library-rules");
        textReader.getCustomMetadata().put("source", "tata-tertib-perpustakaan.txt");

        List<Document> rawDocuments = textReader.read();
        log.info("Berhasil membaca {} dokumen dari file tata tertib.", rawDocuments.size());

        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(150)
                .withMinChunkSizeChars(50)
                .build();
        List<Document> chunks = splitter.apply(rawDocuments);
        log.info("Dokumen dipecah menjadi {} bagian.", chunks.size());

        vectorStore.add(chunks);
        log.info("Dokumen tata tertib berhasil disimpan ke VectorStore.");
    }
}
