package com.example.demo;

import com.example.demo.game.GuessingGameService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class GameRunner implements CommandLineRunner {

    private final GuessingGameService gameService;

    public GameRunner(GuessingGameService gameService) {
        this.gameService = gameService;
    }

    @Override
    public void run(String... args) {
        gameService.start();
        System.exit(0);
    }
}
