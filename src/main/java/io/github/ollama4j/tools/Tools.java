/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.tools;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.yaml.YAMLMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Tools {
    private Tools() {
    }


    public static List<Tool> fromJSONFile(String filePath, Map<String, ToolFunction> functionMap) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> rawTools =
                    mapper.readValue(
                            new File(filePath),
                            new TypeReference<>() {
                            });

            List<Tool> tools = new ArrayList<>();

            for (Map<String, Object> rawTool : rawTools) {
                String json = mapper.writeValueAsString(rawTool);
                Tool tool = mapper.readValue(json, Tool.class);
                String toolName = tool.getToolSpec().getName();
                for (Map.Entry<String, ToolFunction> toolFunctionEntry : functionMap.entrySet()) {
                    if (toolFunctionEntry.getKey().equals(toolName)) {
                        tool.setToolFunction(toolFunctionEntry.getValue());
                    }
                }
                tools.add(tool);
            }
            return tools;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load tools from file: " + filePath, e);
        }
    }

    public static List<Tool> fromYAMLFile(String filePath, Map<String, ToolFunction> functionMap) {
        try {
            ObjectMapper mapper = new YAMLMapper();
            List<Map<String, Object>> rawTools = mapper.readValue(new File(filePath), new TypeReference<>() {
            });
            List<Tool> tools = new ArrayList<>();
            for (Map<String, Object> rawTool : rawTools) {
                String yaml = mapper.writeValueAsString(rawTool);
                Tool tool = mapper.readValue(yaml, Tool.class);
                String toolName = tool.getToolSpec().getName();
                ToolFunction function = functionMap.get(toolName);
                if (function != null) {
                    tool.setToolFunction(function);
                }
                tools.add(tool);
            }
            return tools;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load tools from YAML file: " + filePath, e);
        }
    }
}
