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

/**
 * The type Ollama result.
 */
@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaImageResult {
    /**
     * Get the response time in milliseconds.
     */
    private long responseTime = 0;

    private String model;

    @JsonProperty("created_at")
    private String createdAt;

    private Integer completed;
    private Integer total;
    private boolean done;
    private String image;

    @JsonProperty("done_reason")
    private String doneReason;

    @JsonProperty("total_duration")
    private Long totalDuration;

    @JsonProperty("load_duration")
    private Long loadDuration;

    public long getResponseTime() {
        return responseTime;
    }

    public OllamaImageResult setResponseTime(long responseTime) {
        this.responseTime = responseTime;
        return this;
    }

    public String getModel() {
        return model;
    }

    public OllamaImageResult setModel(String model) {
        this.model = model;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public OllamaImageResult setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCompleted() {
        return completed;
    }

    public OllamaImageResult setCompleted(Integer completed) {
        this.completed = completed;
        return this;
    }

    public Integer getTotal() {
        return total;
    }

    public OllamaImageResult setTotal(Integer total) {
        this.total = total;
        return this;
    }

    public boolean isDone() {
        return done;
    }

    public OllamaImageResult setDone(boolean done) {
        this.done = done;
        return this;
    }

    public String getImage() {
        return image;
    }

    public OllamaImageResult setImage(String image) {
        this.image = image;
        return this;
    }

    public String getDoneReason() {
        return doneReason;
    }

    public OllamaImageResult setDoneReason(String doneReason) {
        this.doneReason = doneReason;
        return this;
    }

    public Long getTotalDuration() {
        return totalDuration;
    }

    public OllamaImageResult setTotalDuration(Long totalDuration) {
        this.totalDuration = totalDuration;
        return this;
    }

    public Long getLoadDuration() {
        return loadDuration;
    }

    public OllamaImageResult setLoadDuration(Long loadDuration) {
        this.loadDuration = loadDuration;
        return this;
    }
}
