/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Class for options for Ollama model.
 */
public class Options {
    private Map<String, Object> optionsMap = new HashMap<>();

    public Options() {
        super();
    }

    public Options(Map<String, Object> optionsMap) {
        if (optionsMap != null)
            this.optionsMap.putAll(optionsMap);
    }

    public Map<String, Object> getOptionsMap() {
        return optionsMap;
    }

    public Options setOptions(Map<String, Object> optionsMap) {
        this.optionsMap = optionsMap;
        return this;
    }

}
