package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Holds the top five scores. There is only ever one leaderboard in the app, so
 * the class is a singleton: the constructor is private and everything goes
 * through getInstance().
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;

    private ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a score, keeps the list sorted from highest to lowest and drops
     * anything that no longer fits in the top five.
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return second.getPlayerScore() - first.getPlayerScore();
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
