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


@SuppressWarnings("SpellCheckingInspection")
public class CustomModelFileContentsRequest {
    private String name;
    private String modelfile;

    public CustomModelFileContentsRequest(String name, String modelfile) {
        this.name = name;
        this.modelfile = modelfile;
    }

    public String getName() {
        return name;
    }

    public CustomModelFileContentsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getModelfile() {
        return modelfile;
    }

    public CustomModelFileContentsRequest setModelfile(String modelfile) {
        this.modelfile = modelfile;
        return this;
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }
}
