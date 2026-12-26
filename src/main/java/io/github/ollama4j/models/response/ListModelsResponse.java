/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.response;

import java.util.List;

public class ListModelsResponse {
    private List<Model> models;

    public List<Model> getModels() {
        return models;
    }

    public ListModelsResponse setModels(List<Model> models) {
        this.models = models;
        return this;
    }
}
