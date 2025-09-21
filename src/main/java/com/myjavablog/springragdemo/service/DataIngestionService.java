package com.myjavablog.springragdemo.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DataIngestionService implements CommandLineRunner {

    @Value("classpath:pdf/SAM_S931_S936_S938_QSG_TC_112124_FINAL.pdf")
    private Resource resource;

    private final VectorStore vectorStore;

    public DataIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) throws Exception {

        // Load the documents from the specified directory
        TikaDocumentReader documentReader = new TikaDocumentReader(resource);

        // Process and split the documents into manageable chunks
        TextSplitter textSplitter = new TokenTextSplitter();
        List<Document> documents = textSplitter.split(documentReader.read());

        // Store the processed chunks into the vector database
        vectorStore.accept(documents);
    }
}
