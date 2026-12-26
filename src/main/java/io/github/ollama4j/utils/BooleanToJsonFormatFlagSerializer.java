/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.utils;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

public class BooleanToJsonFormatFlagSerializer extends ValueSerializer<Boolean> {

    @Override
    public boolean isEmpty(SerializationContext ctxt, Boolean value) {
        return value == null || !value;
    }

    @Override
    public void serialize(Boolean value,
                          JsonGenerator gen,
                          SerializationContext ctxt) throws JacksonException {
        if (value != null && value) {
            gen.writeString("json");
        }

    }
}
