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

import java.util.Objects;

@SuppressWarnings("UnusedReturnValue")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelPullResponse {
    private String status;
    private String digest;
    private long total;
    private long completed;
    private String error;

    public String getStatus() {
        return status;
    }

    public ModelPullResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getDigest() {
        return digest;
    }

    public ModelPullResponse setDigest(String digest) {
        this.digest = digest;
        return this;
    }

    public long getTotal() {
        return total;
    }

    public ModelPullResponse setTotal(long total) {
        this.total = total;
        return this;
    }

    public long getCompleted() {
        return completed;
    }

    public ModelPullResponse setCompleted(long completed) {
        this.completed = completed;
        return this;
    }

    public String getError() {
        return error;
    }

    public ModelPullResponse setError(String error) {
        this.error = error;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ModelPullResponse that = (ModelPullResponse) o;
        return total == that.total && completed == that.completed && Objects.equals(status, that.status) && Objects.equals(digest, that.digest);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, digest, total, completed);
    }
}
