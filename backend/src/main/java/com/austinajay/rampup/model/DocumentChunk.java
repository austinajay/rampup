package com.austinajay.rampup.model;

public record DocumentChunk(
        String chunkId,
        String sourceId,
        String sourceTitle,
        String content,
        double[] embedding
) {}
