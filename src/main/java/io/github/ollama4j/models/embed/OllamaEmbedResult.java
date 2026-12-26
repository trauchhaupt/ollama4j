/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.embed;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@SuppressWarnings("unused")
public class OllamaEmbedResult {
    @JsonProperty("model")
    private String model;

    @JsonProperty("embeddings")
    private List<List<Double>> embeddings;

    @JsonProperty("total_duration")
    private long totalDuration;

    @JsonProperty("load_duration")
    private long loadDuration;

    @JsonProperty("prompt_eval_count")
    private int promptEvalCount;

    public String getModel() {
        return model;
    }

    public OllamaEmbedResult setModel(String model) {
        this.model = model;
        return this;
    }

    public List<List<Double>> getEmbeddings() {
        return embeddings;
    }

    public OllamaEmbedResult setEmbeddings(List<List<Double>> embeddings) {
        this.embeddings = embeddings;
        return this;
    }

    public long getTotalDuration() {
        return totalDuration;
    }

    public OllamaEmbedResult setTotalDuration(long totalDuration) {
        this.totalDuration = totalDuration;
        return this;
    }

    public long getLoadDuration() {
        return loadDuration;
    }

    public OllamaEmbedResult setLoadDuration(long loadDuration) {
        this.loadDuration = loadDuration;
        return this;
    }

    public int getPromptEvalCount() {
        return promptEvalCount;
    }

    public OllamaEmbedResult setPromptEvalCount(int promptEvalCount) {
        this.promptEvalCount = promptEvalCount;
        return this;
    }
}
