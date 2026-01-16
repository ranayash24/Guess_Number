package com.example.demo.score;

import com.example.demo.game.Difficulty;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.Properties;

@Component
public class HighScoreStore {

    private static final String FILE_NAME = "highscores.properties";

    public Integer getBestAttempts(Difficulty difficulty) {
        Properties props = load();
        String value = props.getProperty(difficulty.getLabel());
        if (value == null) return null;

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public boolean updateIfBetter(Difficulty difficulty, int attempts) {
        Properties props = load();

        Integer currentBest = null;
        String value = props.getProperty(difficulty.getLabel());

        if (value != null) {
            try {
                currentBest = Integer.parseInt(value);
            } catch (NumberFormatException ignored) {
            }
        }

        if (currentBest == null || attempts < currentBest) {
            props.setProperty(difficulty.getLabel(), String.valueOf(attempts));
            save(props);
            return true;
        }

        return false;
    }

    private Properties load() {
        Properties props = new Properties();
        File file = new File(FILE_NAME);

        if (!file.exists()) return props;

        try (FileInputStream fis = new FileInputStream(file)) {
            props.load(fis);
        } catch (IOException ignored) {
        }

        return props;
    }

    private void save(Properties props) {
        try (FileOutputStream fos = new FileOutputStream(FILE_NAME)) {
            props.store(fos, "High Scores (Fewest attempts per difficulty)");
        } catch (IOException ignored) {
        }
    }
}
