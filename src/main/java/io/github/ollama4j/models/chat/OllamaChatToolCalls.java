/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.chat;

import io.github.ollama4j.tools.OllamaToolCallsFunction;


@SuppressWarnings("unused")
public class OllamaChatToolCalls {

    private String id;
    private OllamaToolCallsFunction function;

    public String getId() {
        return id;
    }

    public OllamaChatToolCalls setId(String id) {
        this.id = id;
        return this;
    }

    public OllamaToolCallsFunction getFunction() {
        return function;
    }

    public OllamaChatToolCalls setFunction(OllamaToolCallsFunction function) {
        this.function = function;
        return this;
    }
}
