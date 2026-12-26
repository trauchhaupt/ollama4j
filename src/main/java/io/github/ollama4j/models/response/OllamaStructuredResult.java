/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.core.type.TypeReference;

import java.util.List;
import java.util.Map;

import static io.github.ollama4j.utils.Utils.getObjectMapper;

@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaStructuredResult {
    private String response;
    private String thinking;
    private int httpStatusCode;
    private long responseTime = 0;
    private String model;

    private @JsonProperty("created_at") String createdAt;
    private boolean done;
    private @JsonProperty("done_reason") String doneReason;
    private List<Integer> context;
    private @JsonProperty("total_duration") Long totalDuration;
    private @JsonProperty("load_duration") Long loadDuration;
    private @JsonProperty("prompt_eval_count") Integer promptEvalCount;
    private @JsonProperty("prompt_eval_duration") Long promptEvalDuration;
    private @JsonProperty("eval_count") Integer evalCount;
    private @JsonProperty("eval_duration") Long evalDuration;

    public OllamaStructuredResult(String response, long responseTime, int httpStatusCode) {
        this.response = response;
        this.responseTime = responseTime;
        this.httpStatusCode = httpStatusCode;
    }

    public String getResponse() {
        return response;
    }

    public OllamaStructuredResult setResponse(String response) {
        this.response = response;
        return this;
    }

    public String getThinking() {
        return thinking;
    }

    public OllamaStructuredResult setThinking(String thinking) {
        this.thinking = thinking;
        return this;
    }

    public int getHttpStatusCode() {
        return httpStatusCode;
    }

    public OllamaStructuredResult setHttpStatusCode(int httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }

    public long getResponseTime() {
        return responseTime;
    }

    public OllamaStructuredResult setResponseTime(long responseTime) {
        this.responseTime = responseTime;
        return this;
    }

    public String getModel() {
        return model;
    }

    public OllamaStructuredResult setModel(String model) {
        this.model = model;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public OllamaStructuredResult setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public boolean isDone() {
        return done;
    }

    public OllamaStructuredResult setDone(boolean done) {
        this.done = done;
        return this;
    }

    public String getDoneReason() {
        return doneReason;
    }

    public OllamaStructuredResult setDoneReason(String doneReason) {
        this.doneReason = doneReason;
        return this;
    }

    public List<Integer> getContext() {
        return context;
    }

    public OllamaStructuredResult setContext(List<Integer> context) {
        this.context = context;
        return this;
    }

    public Long getTotalDuration() {
        return totalDuration;
    }

    public OllamaStructuredResult setTotalDuration(Long totalDuration) {
        this.totalDuration = totalDuration;
        return this;
    }

    public Long getLoadDuration() {
        return loadDuration;
    }

    public OllamaStructuredResult setLoadDuration(Long loadDuration) {
        this.loadDuration = loadDuration;
        return this;
    }

    public Integer getPromptEvalCount() {
        return promptEvalCount;
    }

    public OllamaStructuredResult setPromptEvalCount(Integer promptEvalCount) {
        this.promptEvalCount = promptEvalCount;
        return this;
    }

    public Long getPromptEvalDuration() {
        return promptEvalDuration;
    }

    public OllamaStructuredResult setPromptEvalDuration(Long promptEvalDuration) {
        this.promptEvalDuration = promptEvalDuration;
        return this;
    }

    public Integer getEvalCount() {
        return evalCount;
    }

    public OllamaStructuredResult setEvalCount(Integer evalCount) {
        this.evalCount = evalCount;
        return this;
    }

    public Long getEvalDuration() {
        return evalDuration;
    }

    public OllamaStructuredResult setEvalDuration(Long evalDuration) {
        this.evalDuration = evalDuration;
        return this;
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }

    /**
     * Get the structured response if the response is a JSON object.
     *
     * @return Map - structured response
     */
    public Map<String, Object> getStructuredResponse() {
        return getObjectMapper()
                .readValue(this.getResponse(), new TypeReference<Map<String, Object>>() {
                });
    }

    /**
     * Get the structured response mapped to a specific class type.
     *
     * @param <T>   The type of class to map the response to
     * @param clazz The class to map the response to
     * @return An instance of the specified class with the response data
     * @throws RuntimeException if there is an error mapping the response
     */
    public <T> T getStructuredResponse(Class<T> clazz) {
        return getObjectMapper().readValue(this.getResponse(), clazz);
    }
}
