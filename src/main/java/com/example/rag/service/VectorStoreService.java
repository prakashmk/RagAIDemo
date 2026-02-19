package com.example.rag.service;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.stereotype.Service;

@Service
public class VectorStoreService {

	private final OpenAiEmbeddingModel embeddingModel;
	private final InMemoryEmbeddingStore<TextSegment> store;

	public VectorStoreService(OpenAiEmbeddingModel embeddingModel) {
		this.embeddingModel = embeddingModel;
		this.store = new InMemoryEmbeddingStore<>();
	}

	public void addText(String text) {
		Embedding embedding = embeddingModel.embed(text).content();
		store.add(embedding, TextSegment.from(text));
	}

	public InMemoryEmbeddingStore<TextSegment> getStore() {
		return store;
	}
}