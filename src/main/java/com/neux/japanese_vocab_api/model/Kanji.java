package com.neux.japanese_vocab_api.model;

public class Kanji {
    private Long id;
    private String character;
    private String onyomi;
    private String kunyomi;
    private String meaning;
    private String level;
    private boolean learned;

    public Kanji(Long id, String character, String onyomi, String kunyomi, String meaning, String level, boolean learned) {
        this.id = id;
        this.character = character;
        this.onyomi = onyomi;
        this.kunyomi = kunyomi;
        this.meaning = meaning;
        this.level = level;
        this.learned = learned;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCharacter() {
        return character;
    }
    public void setCharacter(String character) {
        this.character = character;
    }
    public String getOnyomi() {
        return onyomi;
    }
    public void setOnyomi(String onyomi) {
        this.onyomi = onyomi;
}
    public String getKunyomi() {
        return kunyomi;
    }
    public void setKunyomi(String kunyomi) {
        this.kunyomi = kunyomi;
    }
    public String getMeaning() {
        return meaning;
    }
    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }
    public String getLevel() {
        return level;
    }
    public void setLevel(String level) {
        this.level = level;
    }
    public boolean isLearned() {
        return learned;
    }
    public void setLearned(boolean learned) {
        this.learned = learned;
    }
}
