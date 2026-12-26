/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.chat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaChatResponseModel {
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
    private String error;
    private OllamaChatMessage message;

    public String getModel() {
        return model;
    }

    public OllamaChatResponseModel setModel(String model) {
        this.model = model;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public OllamaChatResponseModel setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getDoneReason() {
        return doneReason;
    }

    public OllamaChatResponseModel setDoneReason(String doneReason) {
        this.doneReason = doneReason;
        return this;
    }

    public boolean isDone() {
        return done;
    }

    public OllamaChatResponseModel setDone(boolean done) {
        this.done = done;
        return this;
    }

    public List<Integer> getContext() {
        return context;
    }

    public OllamaChatResponseModel setContext(List<Integer> context) {
        this.context = context;
        return this;
    }

    public Long getTotalDuration() {
        return totalDuration;
    }

    public OllamaChatResponseModel setTotalDuration(Long totalDuration) {
        this.totalDuration = totalDuration;
        return this;
    }

    public Long getLoadDuration() {
        return loadDuration;
    }

    public OllamaChatResponseModel setLoadDuration(Long loadDuration) {
        this.loadDuration = loadDuration;
        return this;
    }

    public Long getPromptEvalDuration() {
        return promptEvalDuration;
    }

    public OllamaChatResponseModel setPromptEvalDuration(Long promptEvalDuration) {
        this.promptEvalDuration = promptEvalDuration;
        return this;
    }

    public Long getEvalDuration() {
        return evalDuration;
    }

    public OllamaChatResponseModel setEvalDuration(Long evalDuration) {
        this.evalDuration = evalDuration;
        return this;
    }

    public Integer getPromptEvalCount() {
        return promptEvalCount;
    }

    public OllamaChatResponseModel setPromptEvalCount(Integer promptEvalCount) {
        this.promptEvalCount = promptEvalCount;
        return this;
    }

    public Integer getEvalCount() {
        return evalCount;
    }

    public OllamaChatResponseModel setEvalCount(Integer evalCount) {
        this.evalCount = evalCount;
        return this;
    }

    public String getError() {
        return error;
    }

    public OllamaChatResponseModel setError(String error) {
        this.error = error;
        return this;
    }

    public OllamaChatMessage getMessage() {
        return message;
    }

    public OllamaChatResponseModel setMessage(OllamaChatMessage message) {
        this.message = message;
        return this;
    }
}
