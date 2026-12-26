/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.request;

import java.util.Base64;
import java.util.Objects;

@SuppressWarnings("unused")
public class BasicAuth extends Auth {
    private String username;
    private String password;

    public BasicAuth(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public BasicAuth setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public BasicAuth setPassword(String password) {
        this.password = password;
        return this;
    }

    /**
     * Get basic authentication header value.
     *
     * @return basic authentication header value (encoded credentials)
     */
    public String getAuthHeaderValue() {
        final String credentialsToEncode = this.getUsername() + ":" + this.getPassword();
        return "Basic " + Base64.getEncoder().encodeToString(credentialsToEncode.getBytes());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BasicAuth basicAuth = (BasicAuth) o;
        return Objects.equals(username, basicAuth.username) && Objects.equals(password, basicAuth.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, password);
    }
}
