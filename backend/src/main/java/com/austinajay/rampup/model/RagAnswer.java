package com.austinajay.rampup.model;

import java.util.List;

public record RagAnswer(
        String question,
        String answer,
        List<Citation> citations,
        long latencyMs
) {
    public record Citation(
            String sourceId,
            String sourceTitle,
            String excerpt,
            double similarityScore
    ) {}
}
