package org.example;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Player> players = new ArrayList<>();

    public void register(Player player) {
        if (findByName(player.getName()) != null) {
            return; // уже зарегистрирован
        }
        players.add(player);
    }

    public int round(String playerName1, String playerName2) {
        Player player1 = findByName(playerName1);
        Player player2 = findByName(playerName2);

        if (player1 == null) {
            throw new NotRegisteredException("Игрок с именем '" + playerName1 + "' не зарегистрирован");
        }
        if (player2 == null) {
            throw new NotRegisteredException("Игрок с именем '" + playerName2 + "' не зарегистрирован");
        }

        int strength1 = player1.getStrength();
        int strength2 = player2.getStrength();

        if (strength1 > strength2) {
            return 1;
        } else if (strength2 > strength1) {
            return 2;
        } else {
            return 0;
        }
    }

    private Player findByName(String name) {
        for (Player player : players) {
            if (player.getName().equals(name)) {
                return player;
            }
        }
        return null;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }
}
