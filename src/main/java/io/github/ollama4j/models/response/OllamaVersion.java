/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.response;

@SuppressWarnings("unused")
public class OllamaVersion {
    private String version;

    public String getVersion() {
        return version;
    }

    public OllamaVersion setVersion(String version) {
        this.version = version;
        return this;
    }
}
