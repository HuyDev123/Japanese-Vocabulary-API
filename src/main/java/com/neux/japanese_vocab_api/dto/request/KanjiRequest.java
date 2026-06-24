package com.neux.japanese_vocab_api.dto.request;

public class KanjiRequest {
    private String character;
    private String onyomi;
    private String kunyomi;
    private String meaning;
    private String level;
    private boolean learned;

    public KanjiRequest() {
    }

    public KanjiRequest(String character, String onyomi, String kunyomi, String meaning, String level, boolean learned) {
        this.character = character;
        this.onyomi = onyomi;
        this.kunyomi = kunyomi;
        this.meaning = meaning;
        this.level = level;
        this.learned = learned;
    }

    public String getCharacter() {
        return character;
    }

    public String getOnyomi() {
        return onyomi;
    }

    public String getKunyomi() {
        return kunyomi;
    }

    public String getMeaning() {
        return meaning;
    }

    public String getLevel() {
        return level;
    }
    public boolean isLearned() {
        return learned;
    }
}
