package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * A finished round: the name the player typed, the mole coloured avatar they
 * picked and the score they reached.
 */
public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    public Player(String playerName, Drawable playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
