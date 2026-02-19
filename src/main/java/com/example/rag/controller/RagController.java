package com.example.rag.controller;

import org.springframework.web.bind.annotation.*;

import com.example.rag.service.PdfLoaderService;
import com.example.rag.service.RagService;
import com.example.rag.service.VectorStoreService;

import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;

@RestController
@RequestMapping("/rag")
public class RagController {

    private final RagService ragService;
    private final PdfLoaderService pdfLoaderService;
    private final VectorStoreService vectorStoreService;

    @Autowired
    private Environment env;  

    public RagController(RagService ragService,
                         PdfLoaderService pdfLoaderService,
                         VectorStoreService vectorStoreService) {
        this.ragService = ragService;
        this.pdfLoaderService = pdfLoaderService;
        this.vectorStoreService = vectorStoreService;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question) throws Exception {
        String pdfFileName = env.getProperty("rag.pdf.file");

        try (InputStream pdfStream = new ClassPathResource(pdfFileName).getInputStream()) {
            String pdfText = pdfLoaderService.loadPdfText(pdfStream);
            vectorStoreService.addText(pdfText);
        }
        return ragService.askQuestion(question);
    }
}