/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.tools;

import java.util.Map;

@SuppressWarnings("unused")
public class ToolFunctionCallSpec {
    private String name;
    private Map<String, Object> arguments;

    public ToolFunctionCallSpec() {
    }

    public ToolFunctionCallSpec(String name, Map<String, Object> arguments) {
        this.name = name;
        this.arguments = arguments;
    }

    public String getName() {
        return name;
    }

    public ToolFunctionCallSpec setName(String name) {
        this.name = name;
        return this;
    }

    public Map<String, Object> getArguments() {
        return arguments;
    }

    public ToolFunctionCallSpec setArguments(Map<String, Object> arguments) {
        this.arguments = arguments;
        return this;
    }
}
