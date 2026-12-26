/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.request;

import static io.github.ollama4j.utils.Utils.getObjectMapper;


@SuppressWarnings("unused")
public class CustomModelFilePathRequest {
    private String name;
    private String path;

    public CustomModelFilePathRequest(String name, String path) {
        this.name = name;
        this.path = path;
    }

    public String getName() {
        return name;
    }

    public CustomModelFilePathRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getPath() {
        return path;
    }

    public CustomModelFilePathRequest setPath(String path) {
        this.path = path;
        return this;
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }
}
