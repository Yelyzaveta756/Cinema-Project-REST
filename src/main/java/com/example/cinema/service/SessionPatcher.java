package com.example.cinema.service;

import com.example.cinema.exception.BadRequestException;
import com.example.cinema.model.Session;
import com.fasterxml.jackson.databind.JsonNode;
import com.github.fge.jsonpatch.JsonPatch;
import com.github.fge.jsonpatch.JsonPatchException;
import com.github.fge.jsonpatch.Patch;
import com.github.fge.jsonpatch.mergepatch.JsonMergePatch;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
public class SessionPatcher {

    // Jackson 3 - мапер Spring, знає про LocalDateTime і @JsonFormat
    private final ObjectMapper appMapper;

    // Jackson 2 - потрібен лише для бібліотеки json-patch
    private final com.fasterxml.jackson.databind.ObjectMapper patchMapper =
            new com.fasterxml.jackson.databind.ObjectMapper();

    public SessionPatcher(ObjectMapper appMapper) {
        this.appMapper = appMapper;
    }

    public Session applyJsonPatch(Session source, String body) {
        try {
            return apply(source, JsonPatch.fromJson(patchMapper.readTree(body)));
        } catch (IOException e) {
            throw new BadRequestException("Invalid JSON Patch: " + e.getMessage(), e);
        }
    }

    public Session applyMergePatch(Session source, String body) {
        try {
            return apply(source, JsonMergePatch.fromJson(patchMapper.readTree(body)));
        } catch (IOException | JsonPatchException e) {
            throw new BadRequestException("Invalid merge patch: " + e.getMessage(), e);
        }
    }

    private Session apply(Session source, Patch patch) {
        try {
            JsonNode json = patchMapper.readTree(appMapper.writeValueAsString(source));
            json = patch.apply(json);
            return appMapper.readValue(patchMapper.writeValueAsString(json), Session.class);
        } catch (JsonPatchException | IOException | JacksonException e) {
            throw new BadRequestException("Patch cannot be applied: " + e.getMessage(), e);
        }
    }
}