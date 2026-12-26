/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.unittests.jackson;

import io.github.ollama4j.models.chat.OllamaChatMessageRole;
import io.github.ollama4j.models.chat.OllamaChatRequest;
import io.github.ollama4j.utils.Options;
import io.github.ollama4j.utils.OptionsBuilder;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

class TestChatRequestSerialization extends AbstractSerializationTest<OllamaChatRequest> {

    private OllamaChatRequest builder;

    @BeforeEach
    void init() {
        builder = OllamaChatRequest.builder().withModel("DummyModel");
    }

    @Test
    void testRequestOnlyMandatoryFields() {
        OllamaChatRequest req =
                builder.withMessage(OllamaChatMessageRole.USER, "Some prompt").build();
        String jsonRequest = serialize(req);
        assertEqualsAfterUnmarshalling(deserialize(jsonRequest, OllamaChatRequest.class), req);
    }

    @Test
    void testRequestMultipleMessages() {
        OllamaChatRequest req =
                builder.withMessage(OllamaChatMessageRole.SYSTEM, "System prompt")
                        .withMessage(OllamaChatMessageRole.USER, "Some prompt")
                        .build();
        String jsonRequest = serialize(req);
        assertEqualsAfterUnmarshalling(deserialize(jsonRequest, OllamaChatRequest.class), req);
    }

    @Test
    void testRequestWithMessageAndImage() {
        OllamaChatRequest req =
                builder.withMessage(
                                OllamaChatMessageRole.USER,
                                "Some prompt",
                                new ArrayList<>(),
                                List.of(new File("src/test/resources/dog-on-a-boat.jpg")))
                        .build();
        String jsonRequest = serialize(req);
        assertEqualsAfterUnmarshalling(deserialize(jsonRequest, OllamaChatRequest.class), req);
    }

    @Test
    void testRequestWithOptions() {
        Options tmpOptions = new OptionsBuilder()
                .setMirostat(1)
                .setTemperature(1L)
                .setMirostatEta(1L)
                .setMirostatTau(1L)
                .setNumGpu(1)
                .setSeed(1)
                .setTopK(1)
                .setTopP(1)
                .setMinP(1)
                .setCustomOption("cust_float", 1.0f)
                .setCustomOption("cust_int", 1)
                .setCustomOption("cust_str", "custom")
                .build();
        OllamaChatRequest req =
                builder.withMessage(OllamaChatMessageRole.USER, "Some prompt")
                        .withOptions(tmpOptions)
                        .build();

        String jsonRequest = serialize(req);
        OllamaChatRequest deserializeRequest = deserialize(jsonRequest, OllamaChatRequest.class);
        assertEquals(req.toString(), deserializeRequest.toString());
        assertEqualsAfterUnmarshalling(deserializeRequest, req);
        assertEquals(1, deserializeRequest.getOptions().get("mirostat"));
        assertEquals(1.0, deserializeRequest.getOptions().get("temperature"));
        assertEquals(1.0, deserializeRequest.getOptions().get("mirostat_eta"));
        assertEquals(1.0, deserializeRequest.getOptions().get("mirostat_tau"));
        assertEquals(1, deserializeRequest.getOptions().get("num_gpu"));
        assertEquals(1, deserializeRequest.getOptions().get("seed"));
        assertEquals(1, deserializeRequest.getOptions().get("top_k"));
        assertEquals(1.0, deserializeRequest.getOptions().get("top_p"));
        assertEquals(1.0, deserializeRequest.getOptions().get("min_p"));
        assertEquals(1.0, deserializeRequest.getOptions().get("cust_float"));
        assertEquals(1, deserializeRequest.getOptions().get("cust_int"));
        assertEquals("custom", deserializeRequest.getOptions().get("cust_str"));
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    @Test
    void testRequestWithInvalidCustomOption() {

        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new OptionsBuilder()
                        .setCustomOption("cust_obj", new Object())
                        .build());
    }

    @Test
    void testWithJsonFormat() {
        OllamaChatRequest req =
                builder.withMessage(OllamaChatMessageRole.USER, "Some prompt")
                        .setGetJsonResponse()
                        .build();

        String jsonRequest = serialize(req);
        // no jackson deserialization as format property is not boolean ==> omit as
        // deserialization
        // of request is never used in real code anyways
        JSONObject jsonObject = new JSONObject(jsonRequest);
        String requestFormatProperty = jsonObject.getString("format");
        assertEquals("json", requestFormatProperty);
    }

    @Test
    void testWithTemplate() {
        OllamaChatRequest req = builder.setTemplate("System Template").build();
        String jsonRequest = serialize(req);
        assertEqualsAfterUnmarshalling(deserialize(jsonRequest, OllamaChatRequest.class), req);
    }

    @Test
    void testWithKeepAlive() {
        String expectedKeepAlive = "5m";
        OllamaChatRequest req = builder.setKeepAlive(expectedKeepAlive).build();
        String jsonRequest = serialize(req);
        assertEquals(
                expectedKeepAlive,
                deserialize(jsonRequest, OllamaChatRequest.class).getKeepAlive());
    }
}
