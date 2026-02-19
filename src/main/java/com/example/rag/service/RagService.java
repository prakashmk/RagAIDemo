package com.example.rag.service;

import org.springframework.stereotype.Service;

import dev.langchain4j.chain.ConversationalRetrievalChain;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;

@Service
public class RagService {

    private final ConversationalRetrievalChain chain;

    public RagService(OpenAiChatModel chatModel,
                      VectorStoreService vectorStoreService,
                      OpenAiEmbeddingModel embeddingModel) {

        EmbeddingStoreContentRetriever retriever =
                new EmbeddingStoreContentRetriever(vectorStoreService.getStore(),
                                                   embeddingModel,
                                                   3);

        this.chain = ConversationalRetrievalChain.builder()
                .chatModel(chatModel)
                .contentRetriever(retriever)
                .build();
    }

    public String askQuestion(String question) {
        return chain.execute(question);
    }
}