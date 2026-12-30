package com.austinajay.rampup.model;

import java.time.Instant;

public record KnowledgeSource(
        String id,
        String title,
        SourceType sourceType,
        String sourceLocation,
        int chunkCount,
        Instant indexedAt
) {
    public enum SourceType {
        DOCUMENT,
        URL
    }
}
