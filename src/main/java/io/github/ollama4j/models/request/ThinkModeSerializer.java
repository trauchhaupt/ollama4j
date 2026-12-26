/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.request;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

public class ThinkModeSerializer extends ValueSerializer<ThinkMode> {

    @Override
    public void serialize(ThinkMode value,
                          JsonGenerator gen,
                          SerializationContext ctxt) throws JacksonException {
        if (value == null) {
            gen.writeBoolean(false);
            return;
        }
        if (value == ThinkMode.DISABLED || value == ThinkMode.ENABLED) {
            gen.writeBoolean((Boolean) value.getValue());
        } else {
            gen.writeString(value.getValue().toString());
        }

    }
}
