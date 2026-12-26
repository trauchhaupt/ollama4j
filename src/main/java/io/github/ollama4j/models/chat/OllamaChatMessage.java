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
import io.github.ollama4j.utils.FileToBase64Serializer;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NonNull;
import tools.jackson.databind.annotation.JsonSerialize;

import java.util.Collections;
import java.util.List;

import static io.github.ollama4j.utils.Utils.getObjectMapper;

/**
 * Defines a single Message to be used inside a chat request against the ollama /api/chat endpoint.
 *
 * @see <a
 * href="https://github.com/ollama/ollama/blob/main/docs/api.md#generate-a-chat-completion">Generate
 * chat completion</a>
 */
@SuppressWarnings({"NullableProblems", "unused", "UnusedReturnValue"})
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaChatMessage {

    @NonNull
    private OllamaChatMessageRole role;
    @JsonProperty("content")
    @NonNull
    private String response;
    private String thinking;
    @JsonProperty("tool_calls")
    private List<OllamaChatToolCalls> toolCalls;
    @JsonSerialize(using = FileToBase64Serializer.class)
    private List<byte[]> images;

    public OllamaChatMessage() {
        super();
    }

    public OllamaChatMessage(OllamaChatMessageRole role,
                             String response) {
        this.role = role;
        this.response = response;
        this.thinking = null;
        this.toolCalls = Collections.emptyList();
        this.images = Collections.emptyList();
    }

    public OllamaChatMessage(OllamaChatMessageRole role,
                             String response,
                             String thinking,
                             List<OllamaChatToolCalls> toolCalls, List<byte[]> images) {
        this.role = role;
        this.response = response;
        this.thinking = thinking;
        this.toolCalls = toolCalls;
        this.images = images;
    }

    @NonNull
    public OllamaChatMessageRole getRole() {
        return role;
    }

    public OllamaChatMessage setRole(@NonNull OllamaChatMessageRole role) {
        this.role = role;
        return this;
    }

    @NonNull
    public String getResponse() {
        return response;
    }

    public OllamaChatMessage setResponse(@NonNull String response) {
        this.response = response;
        return this;
    }

    public String getThinking() {
        return thinking;
    }

    public OllamaChatMessage setThinking(String thinking) {
        this.thinking = thinking;
        return this;
    }

    @NotNull
    public List<OllamaChatToolCalls> getToolCalls() {
        if (toolCalls == null)
            return Collections.emptyList();
        return toolCalls;
    }

    public OllamaChatMessage setToolCalls(List<OllamaChatToolCalls> toolCalls) {
        this.toolCalls = toolCalls;
        return this;
    }

    @NotNull
    public List<byte[]> getImages() {
        if (images == null)
            return Collections.emptyList();
        return images;
    }

    public OllamaChatMessage setImages(List<byte[]> images) {
        this.images = images;
        return this;
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }
}
