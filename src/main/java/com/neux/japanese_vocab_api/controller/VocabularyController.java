package com.neux.japanese_vocab_api.controller;

import com.neux.japanese_vocab_api.model.Vocabulary;
import org.springframework.web.bind.annotation.*;
import com.neux.japanese_vocab_api.service.VocabularyService;
import com.neux.japanese_vocab_api.dto.request.VocabularyRequest;

import java.util.List;

@RestController
@RequestMapping ("/api/vocabulary")
public class VocabularyController {
    private final VocabularyService vocabularyService;

    public VocabularyController(VocabularyService vocabularyService) {
        this.vocabularyService = vocabularyService;
    }

    @GetMapping
    public List<Vocabulary> getAllVocabulary() {
        return vocabularyService.getAllVocabulary();
    }

    @GetMapping("/{id}")
    public Vocabulary getById(@PathVariable Long id) {
        return vocabularyService.getById(id);
    }

    @PostMapping
    public Vocabulary createVocabulary(@RequestBody VocabularyRequest request){
        return vocabularyService.createVocabulary(request);
    }

    @PutMapping("/{id}")
    public Vocabulary updateVocabulary(@PathVariable Long id, @RequestBody VocabularyRequest request){
        return vocabularyService.updateVocabulary(id, request);
    }

    @DeleteMapping("/{id}")
    public boolean deleteVocabulary(@PathVariable Long id){
        return vocabularyService.deleteVocabulary(id);
    }

    @GetMapping("/search")
    public List<Vocabulary> search(@RequestParam String keyword){
        return vocabularyService.search(keyword);
    }

    @GetMapping("/level/{level}")
    public List<Vocabulary> findByLevel(@PathVariable String level){
        return vocabularyService.findByLevel(level);
    }

    @PatchMapping("/{id}/learned")
    public Vocabulary markAsLearned(@PathVariable Long id){
        return vocabularyService.markAsLearned(id);
    }
}
