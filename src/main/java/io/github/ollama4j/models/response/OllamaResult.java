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
import tools.jackson.core.type.TypeReference;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.github.ollama4j.utils.Utils.getObjectMapper;

/**
 * The type Ollama result.
 */
@SuppressWarnings({"unused", "UnusedReturnValue"})
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaResult {
    /**
     * Get the completion/response text
     */
    private final String response;

    /**
     * Get the thinking text (if available)
     */
    private final String thinking;

    /**
     * Get the response status code.
     */
    private int httpStatusCode;

    /**
     * Get the response time in milliseconds.
     */
    private long responseTime;

    private String model;
    private String createdAt;
    private boolean done;
    private String doneReason;
    private List<Integer> context;
    private Long totalDuration;
    private Long loadDuration;
    private Integer promptEvalCount;
    private Long promptEvalDuration;
    private Integer evalCount;
    private Long evalDuration;

    public OllamaResult(String response, String thinking, long responseTime, int httpStatusCode) {
        this.response = response;
        this.thinking = thinking;
        this.responseTime = responseTime;
        this.httpStatusCode = httpStatusCode;
    }

    @Override
    public String toString() {
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("response", this.response);
        responseMap.put("thinking", this.thinking);
        responseMap.put("httpStatusCode", this.httpStatusCode);
        responseMap.put("responseTime", this.responseTime);
        responseMap.put("model", this.model);
        responseMap.put("createdAt", this.createdAt);
        responseMap.put("done", this.done);
        responseMap.put("doneReason", this.doneReason);
        responseMap.put("context", this.context);
        responseMap.put("totalDuration", this.totalDuration);
        responseMap.put("loadDuration", this.loadDuration);
        responseMap.put("promptEvalCount", this.promptEvalCount);
        responseMap.put("promptEvalDuration", this.promptEvalDuration);
        responseMap.put("evalCount", this.evalCount);
        responseMap.put("evalDuration", this.evalDuration);
        return getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(responseMap);
    }

    public String getResponse() {
        return response;
    }

    public String getThinking() {
        return thinking;
    }

    public int getHttpStatusCode() {
        return httpStatusCode;
    }

    public OllamaResult setHttpStatusCode(int httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }

    public long getResponseTime() {
        return responseTime;
    }

    public OllamaResult setResponseTime(long responseTime) {
        this.responseTime = responseTime;
        return this;
    }

    public String getModel() {
        return model;
    }

    public OllamaResult setModel(String model) {
        this.model = model;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public OllamaResult setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public boolean isDone() {
        return done;
    }

    public OllamaResult setDone(boolean done) {
        this.done = done;
        return this;
    }

    public String getDoneReason() {
        return doneReason;
    }

    public OllamaResult setDoneReason(String doneReason) {
        this.doneReason = doneReason;
        return this;
    }

    public List<Integer> getContext() {
        return context;
    }

    public OllamaResult setContext(List<Integer> context) {
        this.context = context;
        return this;
    }

    public Long getTotalDuration() {
        return totalDuration;
    }

    public OllamaResult setTotalDuration(Long totalDuration) {
        this.totalDuration = totalDuration;
        return this;
    }

    public Long getLoadDuration() {
        return loadDuration;
    }

    public OllamaResult setLoadDuration(Long loadDuration) {
        this.loadDuration = loadDuration;
        return this;
    }

    public Integer getPromptEvalCount() {
        return promptEvalCount;
    }

    public OllamaResult setPromptEvalCount(Integer promptEvalCount) {
        this.promptEvalCount = promptEvalCount;
        return this;
    }

    public Long getPromptEvalDuration() {
        return promptEvalDuration;
    }

    public OllamaResult setPromptEvalDuration(Long promptEvalDuration) {
        this.promptEvalDuration = promptEvalDuration;
        return this;
    }

    public Integer getEvalCount() {
        return evalCount;
    }

    public OllamaResult setEvalCount(Integer evalCount) {
        this.evalCount = evalCount;
        return this;
    }

    public Long getEvalDuration() {
        return evalDuration;
    }

    public OllamaResult setEvalDuration(Long evalDuration) {
        this.evalDuration = evalDuration;
        return this;
    }

    /**
     * Get the structured response if the response is a JSON object.
     *
     * @return Map - structured response
     * @throws IllegalArgumentException if the response is not a valid JSON object
     */
    public Map<String, Object> getStructuredResponse() {
        String responseStr = this.getResponse();
        if (responseStr == null || responseStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Response is empty or null");
        }

        // Check if the response is a valid JSON
        if ((!responseStr.trim().startsWith("{") && !responseStr.trim().startsWith("["))
                || (!responseStr.trim().endsWith("}") && !responseStr.trim().endsWith("]"))) {
            throw new IllegalArgumentException("Response is not a valid JSON object");
        }

        return getObjectMapper()
                .readValue(responseStr, new TypeReference<>() {
                });
    }

    /**
     * Get the structured response mapped to a specific class type.
     *
     * @param <T>   The type of class to map the response to
     * @param clazz The class to map the response to
     * @return An instance of the specified class with the response data
     * @throws IllegalArgumentException if the response is not a valid JSON or is empty
     * @throws RuntimeException         if there is an error mapping the response
     */
    public <T> T as(Class<T> clazz) {
        String responseStr = this.getResponse();
        if (responseStr == null || responseStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Response is empty or null");
        }

        // Check if the response is a valid JSON
        if ((!responseStr.trim().startsWith("{") && !responseStr.trim().startsWith("["))
                || (!responseStr.trim().endsWith("}") && !responseStr.trim().endsWith("]"))) {
            throw new IllegalArgumentException("Response is not a valid JSON object");
        }
        return getObjectMapper().readValue(responseStr, clazz);
    }
}
