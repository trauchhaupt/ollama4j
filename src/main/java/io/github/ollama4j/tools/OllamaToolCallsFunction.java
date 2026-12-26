/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.tools;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Map;


@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaToolCallsFunction {
    private String name;
    private Map<String, Object> arguments;

    public String getName() {
        return name;
    }

    public OllamaToolCallsFunction setName(String name) {
        this.name = name;
        return this;
    }

    public Map<String, Object> getArguments() {
        return arguments;
    }

    public OllamaToolCallsFunction setArguments(Map<String, Object> arguments) {
        this.arguments = arguments;
        return this;
    }
}
