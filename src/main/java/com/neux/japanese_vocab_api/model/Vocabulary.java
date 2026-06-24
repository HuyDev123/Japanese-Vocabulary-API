package com.neux.japanese_vocab_api.model;


public class Vocabulary {
    private Long id;
    private String word;
    private String reading;
    private String meaning;
    private String level;
    boolean learned;

    public Vocabulary(long id, String word, String reading, String meaning, String level, boolean learned) {
        this.id = id;
        this.word = word;
        this.reading = reading;
        this.meaning = meaning;
        this.level = level;
        this.learned = learned;
    }

    public Long getId() {
        return id;
    }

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

    public boolean isLearned() {
        return learned;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public void setReading(String reading) {
        this.reading = reading;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setLearned(boolean learned) {
        this.learned = learned;
    }
}
