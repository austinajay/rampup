package com.austinajay.rampup.service;

import com.austinajay.rampup.model.DocumentChunk;
import com.austinajay.rampup.model.KnowledgeSource;
import com.austinajay.rampup.model.KnowledgeSource.SourceType;
import com.austinajay.rampup.model.RagAnswer;
import com.austinajay.rampup.model.RagAnswer.Citation;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeBaseService {

    private final TextChunker chunker;
    private final EmbeddingService embeddingService;
    private final Map<String, KnowledgeSource> sources = new ConcurrentHashMap<>();
    private final List<DocumentChunk> chunks = new CopyOnWriteArrayList<>();

    public KnowledgeBaseService(TextChunker chunker, EmbeddingService embeddingService) {
        this.chunker = chunker;
        this.embeddingService = embeddingService;
    }

    public KnowledgeSource ingest(String title, SourceType type, String location, String rawText) {
        String sourceId = "src-" + UUID.randomUUID().toString().substring(0, 8);
        List<String> splitChunks = chunker.chunk(rawText);
        int idx = 0;
        for (String text : splitChunks) {
            String chunkId = sourceId + "-c" + (++idx);
            chunks.add(new DocumentChunk(
                    chunkId,
                    sourceId,
                    title,
                    text,
                    embeddingService.embed(text)));
        }
        var source = new KnowledgeSource(sourceId, title, type, location, splitChunks.size(), Instant.now());
        sources.put(sourceId, source);
        return source;
    }

    public List<KnowledgeSource> listSources() {
        return sources.values().stream()
                .sorted(Comparator.comparing(KnowledgeSource::indexedAt).reversed())
                .toList();
    }

    public boolean deleteSource(String sourceId) {
        KnowledgeSource removed = sources.remove(sourceId);
        if (removed == null) {
            return false;
        }
        chunks.removeIf(c -> c.sourceId().equals(sourceId));
        return true;
    }

    public RagAnswer ask(String question, int topK) {
        long start = System.currentTimeMillis();
        double[] queryVec = embeddingService.embed(question);

        List<Citation> citations = chunks.stream()
                .map(c -> new Citation(
                        c.sourceId(),
                        c.sourceTitle(),
                        c.content(),
                        Math.round(embeddingService.cosineSimilarity(queryVec, c.embedding()) * 1000.0) / 1000.0))
                .filter(c -> c.similarityScore() > 0.0)
                .sorted(Comparator.comparingDouble(Citation::similarityScore).reversed())
                .limit(Math.max(1, topK))
                .toList();

        String answer = citations.isEmpty()
                ? "No indexed onboarding documents matched your question yet. Upload a handbook or training URL first."
                : "Based on " + citations.get(0).sourceTitle() + ": " + citations.get(0).excerpt();

        long elapsed = System.currentTimeMillis() - start;
        return new RagAnswer(question, answer, citations, elapsed);
    }
}
