package com.neux.japanese_vocab_api.service;

import com.neux.japanese_vocab_api.dto.request.KanjiRequest;
import com.neux.japanese_vocab_api.model.Kanji;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class KanjiService {
    private final List<Kanji> kanjiList =  new ArrayList<>();
    private Long currentId = 3L;

    public KanjiService(){
        kanjiList.add(new Kanji(1L, "日", "ニチ、ジツ", "ひ、-び、-か", "day, sun, Japan, counter for days", "N5", false));
        kanjiList.add(new Kanji(2L, "一", "イチ、イツ", "ひと-、ひと.つ", "one, one radical (no.1)", "N5", false));
        kanjiList.add(new Kanji(3L, "国", "コク", "くに", "country, nation, state", "N5", false));
    }

    public List<Kanji> getAllKanjiList(){
        return kanjiList;
    }

    public Kanji getKanjiById(Long id){
        return kanjiList.stream().filter(kanji -> kanji.getId().equals(id)).findFirst().orElse(null);
    }

    public Kanji createKanjiList(KanjiRequest request){
        currentId++;
        Kanji kanji = new Kanji(currentId, request.getCharacter(), request.getOnyomi(), request.getKunyomi(), request.getMeaning(), request.getLevel(), false);
        kanjiList.add(kanji);
        return kanji;

    }

    public Kanji updateKanjiList(Long id, KanjiRequest request){
        Kanji kanji = getKanjiById(id);
        if(kanji == null){
            return null;
        }
        kanji.setCharacter(request.getCharacter());
        kanji.setOnyomi(request.getOnyomi());
        kanji.setKunyomi(request.getKunyomi());
        kanji.setMeaning(request.getMeaning());
        kanji.setLevel(request.getLevel());
        return kanji;
    }

    public boolean deleteKanjiById(Long id){
        Kanji kanji = getKanjiById(id);
        if(kanji == null){
            return false;
        }
        kanjiList.remove(kanji);
        return true;
    }

    public List<Kanji> searchKanji(String keyword){
        return kanjiList.stream().filter(kanji -> kanji.getCharacter().toLowerCase().contains(keyword)
                || kanji.getMeaning().toLowerCase().contains(keyword)
                || kanji.getOnyomi().toLowerCase().contains(keyword)
                || kanji.getKunyomi().toLowerCase().contains(keyword))
                .toList();
    }

    public List<Kanji> findByLevel(String level){
        return kanjiList.stream().filter(kanji -> kanji.getLevel().equalsIgnoreCase(level)).toList();
    }

    public List<Kanji> markAsLearned(long id){
        Kanji kanji = getKanjiById(id);
        if(kanji == null){
            return null;
        }
        kanji.setLearned(true);
        return kanjiList;
    }

}
