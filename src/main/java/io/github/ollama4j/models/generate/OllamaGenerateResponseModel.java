/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.generate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaGenerateResponseModel {
    private String model;
    @JsonProperty("created_at")
    private String createdAt;
    @JsonProperty("done_reason")
    private String doneReason;
    private boolean done;
    private List<Integer> context;
    @JsonProperty("total_duration")
    private Long totalDuration;
    @JsonProperty("load_duration")
    private Long loadDuration;
    @JsonProperty("prompt_eval_duration")
    private Long promptEvalDuration;
    @JsonProperty("eval_duration")
    private Long evalDuration;
    @JsonProperty("prompt_eval_count")
    private Integer promptEvalCount;
    @JsonProperty("eval_count")
    private Integer evalCount;
    private String response;
    private String thinking;

    public String getModel() {
        return model;
    }

    public OllamaGenerateResponseModel setModel(String model) {
        this.model = model;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public OllamaGenerateResponseModel setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getDoneReason() {
        return doneReason;
    }

    public OllamaGenerateResponseModel setDoneReason(String doneReason) {
        this.doneReason = doneReason;
        return this;
    }

    public boolean isDone() {
        return done;
    }

    public OllamaGenerateResponseModel setDone(boolean done) {
        this.done = done;
        return this;
    }

    public List<Integer> getContext() {
        return context;
    }

    public OllamaGenerateResponseModel setContext(List<Integer> context) {
        this.context = context;
        return this;
    }

    public Long getTotalDuration() {
        return totalDuration;
    }

    public OllamaGenerateResponseModel setTotalDuration(Long totalDuration) {
        this.totalDuration = totalDuration;
        return this;
    }

    public Long getLoadDuration() {
        return loadDuration;
    }

    public OllamaGenerateResponseModel setLoadDuration(Long loadDuration) {
        this.loadDuration = loadDuration;
        return this;
    }

    public Long getPromptEvalDuration() {
        return promptEvalDuration;
    }

    public OllamaGenerateResponseModel setPromptEvalDuration(Long promptEvalDuration) {
        this.promptEvalDuration = promptEvalDuration;
        return this;
    }

    public Long getEvalDuration() {
        return evalDuration;
    }

    public OllamaGenerateResponseModel setEvalDuration(Long evalDuration) {
        this.evalDuration = evalDuration;
        return this;
    }

    public Integer getPromptEvalCount() {
        return promptEvalCount;
    }

    public OllamaGenerateResponseModel setPromptEvalCount(Integer promptEvalCount) {
        this.promptEvalCount = promptEvalCount;
        return this;
    }

    public Integer getEvalCount() {
        return evalCount;
    }

    public OllamaGenerateResponseModel setEvalCount(Integer evalCount) {
        this.evalCount = evalCount;
        return this;
    }

    public String getResponse() {
        return response;
    }

    public OllamaGenerateResponseModel setResponse(String response) {
        this.response = response;
        return this;
    }

    public String getThinking() {
        return thinking;
    }

    public OllamaGenerateResponseModel setThinking(String thinking) {
        this.thinking = thinking;
        return this;
    }
}
