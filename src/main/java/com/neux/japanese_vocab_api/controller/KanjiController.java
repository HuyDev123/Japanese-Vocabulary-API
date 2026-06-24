package com.neux.japanese_vocab_api.controller;

import com.neux.japanese_vocab_api.dto.request.KanjiRequest;
import com.neux.japanese_vocab_api.model.Kanji;
import com.neux.japanese_vocab_api.service.KanjiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kanji")
public class KanjiController {

    private final KanjiService kanjiService;

    public KanjiController(KanjiService kanjiService) {
        this.kanjiService = kanjiService;
    }

    @GetMapping
    public List<Kanji> getAllKanjiList(){
        return kanjiService.getAllKanjiList();
    }

    @GetMapping("/{id}")
    public Kanji getKanjiById(@PathVariable long id){
        return kanjiService.getKanjiById(id);
    }

    @PostMapping
    public Kanji createKanji(@RequestBody KanjiRequest request){
        return kanjiService.createKanjiList(request);
    }

    @PutMapping("/{id}")
    public Kanji updateKanji(@PathVariable long id, @RequestBody KanjiRequest request){
        return kanjiService.updateKanjiList(id, request);
    }

    @DeleteMapping("/{id}")
    public boolean deleteKanjiById(@PathVariable long id){
        return kanjiService.deleteKanjiById(id);
    }

    @GetMapping("/search")
    public List<Kanji> searchKanji(@RequestParam String keyword) {
        return kanjiService.searchKanji(keyword);
    }

    @GetMapping("/level/{level}")
    public List<Kanji> findByLevel(@PathVariable String level){
        return kanjiService.findByLevel(level);
    }

    @PatchMapping("/{id}/learned")
    public List<Kanji>markAsLearned(@PathVariable Long id){
        return kanjiService.markAsLearned(id);
    }

}
