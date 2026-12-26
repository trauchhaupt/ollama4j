/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.unittests;

import io.github.ollama4j.utils.BooleanToJsonFormatFlagSerializer;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.annotation.JsonSerialize;

import static org.junit.jupiter.api.Assertions.*;

class TestBooleanToJsonFormatFlagSerializer {

    @Test
    void testSerializeTrueWritesJsonString() {
        ObjectMapper mapper = new ObjectMapper();

        Holder holder = new Holder();
        holder.formatJson = true;

        String json = mapper.writeValueAsString(holder);
        assertEquals("{\"formatJson\":\"json\"}", json);
    }

    @Test
    void testSerializeFalseOmittedByIsEmpty() {
        ObjectMapper mapper = new ObjectMapper();

        Holder holder = new Holder();
        holder.formatJson = false;

        String json = mapper.writeValueAsString(holder);
        assertEquals("{\"formatJson\"}", json);
    }

    static class Holder {
        @JsonSerialize(using = BooleanToJsonFormatFlagSerializer.class)
        public Boolean formatJson;
    }
}
