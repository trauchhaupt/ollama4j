/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.chat;

import com.fasterxml.jackson.annotation.JsonValue;
import io.github.ollama4j.exceptions.RoleNotFoundException;

import java.util.ArrayList;
import java.util.List;

/**
 * Defines the possible Chat Message roles.
 */
@SuppressWarnings("unused")
public class OllamaChatMessageRole {
    public static final OllamaChatMessageRole SYSTEM = new OllamaChatMessageRole("system");
    public static final OllamaChatMessageRole USER = new OllamaChatMessageRole("user");
    public static final OllamaChatMessageRole ASSISTANT = new OllamaChatMessageRole("assistant");
    public static final OllamaChatMessageRole TOOL = new OllamaChatMessageRole("tool");
    private static final List<OllamaChatMessageRole> roles = new ArrayList<>(List.of(SYSTEM, USER, ASSISTANT, TOOL));
    @JsonValue
    private final String roleName;

    public OllamaChatMessageRole(String roleName) {
        this.roleName = roleName;
    }

    public static OllamaChatMessageRole newCustomRole(String roleName) {
        OllamaChatMessageRole ollamaChatMessageRole = new OllamaChatMessageRole(roleName);
        roles.add(ollamaChatMessageRole);
        return ollamaChatMessageRole;
    }

    public static List<OllamaChatMessageRole> getRoles() {
        return new ArrayList<>(roles);
    }

    public static OllamaChatMessageRole getRole(String roleName) throws RoleNotFoundException {
        for (OllamaChatMessageRole role : roles) {
            if (role.roleName.equals(roleName)) {
                return role;
            }
        }
        throw new RoleNotFoundException("Invalid role name: " + roleName);
    }

    public String getRoleName() {
        return roleName;
    }

    @Override
    public String toString() {
        return roleName;
    }
}
