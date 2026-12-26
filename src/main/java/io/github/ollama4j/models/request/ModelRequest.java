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

public class ModelRequest {
    private String name;

    public ModelRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ModelRequest setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }
}
