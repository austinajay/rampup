package com.austinajay.rampup;

import static org.assertj.core.api.Assertions.assertThat;

import com.austinajay.rampup.model.KnowledgeSource.SourceType;
import com.austinajay.rampup.service.EmbeddingService;
import com.austinajay.rampup.service.KnowledgeBaseService;
import com.austinajay.rampup.service.TextChunker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class KnowledgeBaseServiceTest {

    private KnowledgeBaseService service;

    @BeforeEach
    void setUp() {
        service = new KnowledgeBaseService(new TextChunker(), new EmbeddingService());
    }

    @Test
    void ingestAndAskReturnsGroundedCitation() {
        service.ingest(
                "Engineering Onboarding Handbook",
                SourceType.DOCUMENT,
                "handbook.md",
                "New hires receive laptop setup instructions on day one and complete security training in week one.");

        var answer = service.ask("When do new hires complete security training?", 3);

        assertThat(answer.citations()).isNotEmpty();
        assertThat(answer.citations().get(0).sourceTitle()).isEqualTo("Engineering Onboarding Handbook");
        assertThat(answer.answer()).contains("Engineering Onboarding Handbook");
    }

    @Test
    void deleteSourceRemovesChunks() {
        var source = service.ingest(
                "Benefits Guide",
                SourceType.URL,
                "https://internal.example.com/benefits",
                "Health insurance enrollment opens during your first thirty days.");

        boolean deleted = service.deleteSource(source.id());

        assertThat(deleted).isTrue();
        assertThat(service.listSources()).isEmpty();
    }
}
