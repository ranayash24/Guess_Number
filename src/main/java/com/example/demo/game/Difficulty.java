package com.example.demo.game;

public enum Difficulty {
    EASY(1, "Easy", 10),
    MEDIUM(2, "Medium", 5),
    HARD(3, "Hard", 3);

    private final int choice;
    private final String label;
    private final int chances;

    Difficulty(int choice, String label, int chances) {
        this.choice = choice;
        this.label = label;
        this.chances = chances;
    }

    public int getChoice() {
        return choice;
    }

    public String getLabel() {
        return label;
    }

    public int getChances() {
        return chances;
    }

    public static Difficulty fromChoice(int choice) {
        for (Difficulty d : values()) {
            if (d.choice == choice) return d;
        }
        return null;
    }
}
