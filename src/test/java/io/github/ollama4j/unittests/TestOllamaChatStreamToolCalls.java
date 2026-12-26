/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.unittests;

import com.sun.net.httpserver.HttpServer;
import io.github.ollama4j.models.chat.*;
import io.github.ollama4j.models.request.OllamaChatEndpointCaller;
import io.github.ollama4j.tools.OllamaToolCallsFunction;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestOllamaChatStreamToolCalls {

    private static String chunk(String toolName, boolean done) {
        String toolCalls =
                toolName == null
                        ? ""
                        : ",\"tool_calls\":[{\"function\":{\"name\":\""
                        + toolName
                        + "\",\"arguments\":{}}}]";
        return "{\"model\":\"m\",\"created_at\":\"2025-01-01T00:00:00Z\",\"message\":"
                + "{\"role\":\"assistant\",\"content\":\"\""
                + toolCalls
                + "},\"done\":"
                + done
                + "}\n";
    }

    @Test
    void streamingKeepsToolCallsFromEveryChunk() throws Exception {
        String body = chunk("a", false) + chunk("b", false) + chunk(null, true);
        HttpServer server =
                HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/api/chat",
                exchange -> {
                    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
                    exchange.getResponseHeaders().add("Content-Type", "application/x-ndjson");
                    exchange.sendResponseHeaders(200, bytes.length);
                    exchange.getResponseBody().write(bytes);
                    exchange.close();
                });
        server.start();
        try {
            String host = "http://localhost:" + server.getAddress().getPort();
            OllamaChatEndpointCaller caller = new OllamaChatEndpointCaller(host, null, 30);
            OllamaChatRequest request = OllamaChatRequest.builder()
                    .withModel("m")
                    .setStream(true)
                    .withMessage(OllamaChatMessageRole.USER, "hi");
            OllamaChatResult result = caller.callSync(request);
            OllamaChatMessage message = result.getResponseModel().getMessage();
            List<String> names = message.getToolCalls()
                    .stream()
                    .map(OllamaChatToolCalls::getFunction)
                    .map(OllamaToolCallsFunction::getName)
                    .collect(Collectors.toList());
            assertEquals(List.of("a", "b"), names);
        } finally {
            server.stop(0);
        }
    }
}
