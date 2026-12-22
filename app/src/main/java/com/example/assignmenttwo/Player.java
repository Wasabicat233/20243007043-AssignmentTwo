
package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

// Stores the player's name, avatar and game score.
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    // Initialize a player with their name, avatar and score.
    public Player(String playerName, Drawable playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    // Return the player's name.
    public String getPlayerName() {
        return playerName;
    }

    // Return the player's avatar.
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    // Return the player's score.
    public int getPlayerScore() {
        return playerScore;
    }
}
