/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.unittests;

import io.github.ollama4j.utils.FileToBase64Serializer;
import io.github.ollama4j.utils.Utils;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.annotation.JsonSerialize;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestFileToBase64Serializer {

    @Test
    void testSerializeByteArraysToBase64Array() {
        ObjectMapper mapper = Utils.getObjectMapper();

        Holder holder = new Holder();
        holder.images = List.of("hello".getBytes(), "world".getBytes());

        String json = mapper.writeValueAsString(holder);
        // Base64 of "hello" = aGVsbG8=, of "world" = d29ybGQ=
        assertEquals("{\"images\":[\"aGVsbG8=\",\"d29ybGQ=\"]}", json);
    }

    static class Holder {
        @JsonSerialize(using = FileToBase64Serializer.class)
        public List<byte[]> images;
    }
}
