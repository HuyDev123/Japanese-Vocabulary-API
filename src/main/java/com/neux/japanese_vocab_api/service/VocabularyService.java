package com.neux.japanese_vocab_api.service;

import com.neux.japanese_vocab_api.dto.request.VocabularyRequest;
import com.neux.japanese_vocab_api.model.Vocabulary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VocabularyService {
    private final List<Vocabulary> vocabularyList = new ArrayList<>();
    private Long currentId = 3L;

    public VocabularyService() {
        vocabularyList.add(new Vocabulary(1L, "猫", "ねこ", "cat", "N5", false));
        vocabularyList.add(new Vocabulary(2L, "犬", "いぬ", "dog", "N5", false));
        vocabularyList.add(new Vocabulary(3L, "食べる", "たべる", "to eat", "N5", false));
    }

    public List<Vocabulary> getAllVocabulary() {
        return vocabularyList;
    }

    public Vocabulary getById(long id) {
        return vocabularyList.stream().filter(v -> v.getId().equals(id))
                .findFirst()
                .orElse(new Vocabulary(0L, "Not Found Item", "", "", "",false));
    }

    public Vocabulary createVocabulary(VocabularyRequest request) {
        currentId++;
        Vocabulary newVocabulary = new Vocabulary(currentId, request.getWord(), request.getReading(), request.getMeaning(), request.getLevel(), false);
        vocabularyList.add(newVocabulary);
        return newVocabulary;
    }

    public Vocabulary updateVocabulary(long id, VocabularyRequest request) {
        Vocabulary vocabulary = getById(id);
        if (vocabulary == null){
            return null;
        }

        vocabulary.setWord(request.getWord());
        vocabulary.setReading(request.getReading());
        vocabulary.setMeaning(request.getMeaning());
        vocabulary.setLevel(request.getLevel());
        return vocabulary;
    }

    public boolean deleteVocabulary(long id) {
        Vocabulary vocabulary = getById(id);
        if(vocabulary == null){
            return false;
        }
        vocabularyList.remove(vocabulary);
        return true;
    }

    public List<Vocabulary> search(String keyword) {
        return vocabularyList.stream().filter(vocabulary -> vocabulary.getWord().contains(keyword)
        || vocabulary.getReading().contains(keyword)
                || vocabulary.getMeaning().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public List<Vocabulary> findByLevel(String level){
        return vocabularyList.stream().filter(vocabulary -> vocabulary.getLevel().equalsIgnoreCase(level))
                .toList();
    }

    public Vocabulary markAsLearned(long id){
        Vocabulary vocabulary = getById(id);
        if (vocabulary == null){
            return null;
        }
        vocabulary.setLearned(true);
        return vocabulary;
    }


}
