/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.unittests.jackson;

import io.github.ollama4j.tools.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.databind.JsonNode;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TestToolSerialization extends AbstractSerializationTest<Tool> {

    private static Tool tool(Map<String, Property> properties) {
        return new Tool().setToolSpec(
                new ToolSpec()
                        .setName("add_tags")
                        .setDescription("Add tags to a note")
                        .setParameters(Parameters.of(properties))
        );
    }

    private JsonNode sentProperties(Tool tool) {
        return mapper.readTree(serialize(tool)).at("/function/parameters/properties");
    }

    @Test
    void testItemsAreSerialized() {
        Tool tool =
                tool(
                        Map.of(
                                "tags",
                                new Property()
                                        .setType("array")
                                        .setDescription("Tags to add")
                                        .setItems(Map.of("type", "string")),
                                "matrix",
                                new Property()
                                        .setType("array")
                                        .setDescription("Rows of numbers")
                                        .setItems(
                                                Map.of(
                                                        "type",
                                                        "array",
                                                        "items",
                                                        Map.of("type", "integer")))
                        ));

        JsonNode properties = sentProperties(tool);

        assertEquals(mapper.readTree("{\"type\":\"string\"}"), properties.at("/tags/items"));
        assertEquals(
                mapper.readTree("{\"type\":\"array\",\"items\":{\"type\":\"integer\"}}"),
                properties.at("/matrix/items"));
        String jsonOfTool = serialize(tool);
        Tool deserializedJson = deserialize(jsonOfTool, Tool.class);
        assertEqualsAfterUnmarshalling(deserializedJson, tool);
    }

    @Test
    void testItemsAreLeftOutWhenNotSet() {
        Tool tool =
                tool(
                        Map.of(
                                "note",
                                new Property()
                                        .setType("string")
                                        .setDescription("The note")));

        assertEquals(
                mapper.readTree("{\"note\":{\"type\":\"string\",\"description\":\"The note\"}}"),
                sentProperties(tool));
    }

    @Test
    void testParametersToStringIncludesItems() {
        Parameters parameters =
                Parameters.of(
                        Map.of(
                                "tags",
                                new Property()
                                        .setType("array")
                                        .setDescription("Tags to add")
                                        .setItems(Map.of("type", "string")),
                                "note",
                                new Property()
                                        .setType("string")
                                        .setDescription("The note")));

        JsonNode properties = mapper.readTree(parameters.toString()).get("properties");

        assertEquals(mapper.readTree("{\"type\":\"string\"}"), properties.at("/tags/items"));
        assertFalse(properties.get("note").has("items"));
    }

    @Test
    void testItemsAreReadFromJsonFile(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("tools.json");
        Files.writeString(
                file,
                """
                        [{
                            "type": "function",
                            "function": {
                                "name": "add_tags",
                                "description": "Add tags to a note",
                                "parameters": {
                                    "properties": {
                                        "tags": {
                                            "type": "array",
                                            "description": "Tags to add",
                                            "items": {"type": "string"}
                                        }
                                    },
                                    "required": ["tags"]
                                }
                            }
                        }]
                        """);

        List<Tool> tools = Tools.fromJSONFile(file.toString(), Map.of());

        assertEquals(
                Map.of("type", "string"),
                tools.getFirst().getToolSpec().getParameters().getProperties().get("tags").getItems());
    }
}
