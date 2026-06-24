package com.neux.japanese_vocab_api.dto.request;


public class VocabularyRequest {
    private String word;
    private String reading;
    private String meaning;
    private String level;

    public String getWord() {
        return word;
    }

    public String getReading() {
        return reading;
    }

    public String getMeaning() {
        return meaning;
    }

    public String getLevel() {
        return level;
    }
}
