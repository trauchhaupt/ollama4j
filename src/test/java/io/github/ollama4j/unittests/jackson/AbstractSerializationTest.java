/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.unittests.jackson;

import io.github.ollama4j.utils.Utils;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

public abstract class AbstractSerializationTest<T> {

    protected ObjectMapper mapper = Utils.getObjectMapper();

    protected String serialize(T obj) {
        return mapper.writeValueAsString(obj);
    }

    protected T deserialize(String jsonObject, Class<T> deserializationClass) {
        return mapper.readValue(jsonObject, deserializationClass);
    }

    protected void assertEqualsAfterUnmarshalling(T unmarshalledObject, T req) {
        assertEquals(req, unmarshalledObject);
    }
}
