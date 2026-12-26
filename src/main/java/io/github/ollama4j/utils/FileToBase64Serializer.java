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

import java.util.Base64;
import java.util.Collection;

public class FileToBase64Serializer extends ValueSerializer<Collection<byte[]>> {

    @Override
    public void serialize(Collection<byte[]> value,
                          JsonGenerator jsonGenerator,
                          SerializationContext ctxt) throws JacksonException {
        jsonGenerator.writeStartArray();
        for (byte[] file : value) {
            jsonGenerator.writeString(Base64.getEncoder().encodeToString(file));
        }
        jsonGenerator.writeEndArray();

    }
}
