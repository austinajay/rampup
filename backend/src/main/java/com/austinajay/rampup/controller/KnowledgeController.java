package com.austinajay.rampup.controller;

import com.austinajay.rampup.model.KnowledgeSource;
import com.austinajay.rampup.model.KnowledgeSource.SourceType;
import com.austinajay.rampup.model.RagAnswer;
import com.austinajay.rampup.service.KnowledgeBaseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*")
public class KnowledgeController {

    private final KnowledgeBaseService knowledgeBaseService;

    public KnowledgeController(KnowledgeBaseService knowledgeBaseService) {
        this.knowledgeBaseService = knowledgeBaseService;
    }

    public record DocumentIngestRequest(
            @NotBlank String title,
            @NotBlank String content
    ) {}

    public record UrlIngestRequest(
            @NotBlank String title,
            @NotBlank String url,
            @NotBlank String extractedContent
    ) {}

    public record AskRequest(
            @NotBlank String question,
            Integer topK
    ) {}

    @PostMapping("/sources/document")
    @ResponseStatus(HttpStatus.CREATED)
    public KnowledgeSource ingestDocument(@Valid @RequestBody DocumentIngestRequest request) {
        return knowledgeBaseService.ingest(
                request.title(), SourceType.DOCUMENT, "uploaded-document", request.content());
    }

    @PostMapping("/sources/url")
    @ResponseStatus(HttpStatus.CREATED)
    public KnowledgeSource ingestUrl(@Valid @RequestBody UrlIngestRequest request) {
        return knowledgeBaseService.ingest(
                request.title(), SourceType.URL, request.url(), request.extractedContent());
    }

    @GetMapping("/sources")
    public List<KnowledgeSource> listSources() {
        return knowledgeBaseService.listSources();
    }

    @DeleteMapping("/sources/{id}")
    public ResponseEntity<Void> deleteSource(@PathVariable String id) {
        return knowledgeBaseService.deleteSource(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @PostMapping("/rag/ask")
    public RagAnswer ask(@Valid @RequestBody AskRequest request) {
        int topK = request.topK() != null ? request.topK() : 3;
        return knowledgeBaseService.ask(request.question(), topK);
    }
}
