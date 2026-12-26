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
import jakarta.validation.constraints.NotNull;

import java.util.*;

import static io.github.ollama4j.utils.Utils.getObjectMapper;

@SuppressWarnings({"NullableProblems", "UnusedReturnValue"})
public class OllamaEmbedRequest {
    @NotNull
    private String model;

    @NotNull
    private List<String> input;

    private Map<String, Object> options;

    @JsonProperty(value = "keep_alive")
    private String keepAlive;

    @JsonProperty(value = "truncate")
    private Boolean truncate = true;

    public OllamaEmbedRequest() {
        this.input = new ArrayList<>();
        this.options = new HashMap<>();
    }

    public OllamaEmbedRequest(String model, List<String> input) {
        this.model = model;
        this.input = input;
    }

    public String getModel() {
        return model;
    }

    public OllamaEmbedRequest setModel(String model) {
        this.model = model;
        return this;
    }

    public List<String> getInput() {
        return input;
    }

    public OllamaEmbedRequest setInput(List<String> input) {
        this.input = input;
        return this;
    }

    public Map<String, Object> getOptions() {
        return options;
    }

    public OllamaEmbedRequest setOptions(Map<String, Object> options) {
        this.options = options;
        return this;
    }

    public String getKeepAlive() {
        return keepAlive;
    }

    public OllamaEmbedRequest setKeepAlive(String keepAlive) {
        this.keepAlive = keepAlive;
        return this;
    }

    public Boolean getTruncate() {
        return truncate;
    }

    public OllamaEmbedRequest setTruncate(Boolean truncate) {
        this.truncate = truncate;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        OllamaEmbedRequest that = (OllamaEmbedRequest) o;
        return Objects.equals(toString(), that.toString());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(toString());
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }
}
