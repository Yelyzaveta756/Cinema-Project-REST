package com.example.cinema.service;

import com.example.cinema.model.Session;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jsonpatch.JsonPatch;
import com.github.fge.jsonpatch.JsonPatchException;
import com.github.fge.jsonpatch.Patch;
import com.github.fge.jsonpatch.mergepatch.JsonMergePatch;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SessionPatcher {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public Session applyJsonPatch(Session source, String body) {
        try {
            return apply(source, JsonPatch.fromJson(objectMapper.readTree(body)));
        } catch (IOException e) {
            throw new IllegalArgumentException("Invalid JSON Patch: " + e.getMessage());
        }
    }

    public Session applyMergePatch(Session source, String body) {
        try {
            return apply(source, JsonMergePatch.fromJson(objectMapper.readTree(body)));
        } catch (IOException | JsonPatchException e) {
            throw new IllegalArgumentException("Invalid merge patch: " + e.getMessage());
        }
    }

    private Session apply(Session source, Patch patch) {
        try {
            JsonNode json = objectMapper.valueToTree(source);
            json = patch.apply(json);
            return objectMapper.treeToValue(json, Session.class);
        } catch (JsonPatchException | JsonProcessingException e) {
            throw new IllegalArgumentException("Patch cannot be applied: " + e.getMessage());
        }
    }
}
