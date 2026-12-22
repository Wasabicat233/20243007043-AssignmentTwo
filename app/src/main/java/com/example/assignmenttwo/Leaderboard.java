
package com.example.assignmenttwo;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Collections;

public class Leaderboard {

    // Maximum number of players displayed on the leaderboard.
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static Leaderboard instance;

    private ArrayList<Player> leaderboard;
    private ArrayList<String> colorStringList;

    private final Context appContext;
    private static final String PREF_NAME = "whack_mole_leader";

    // Initialize the leaderboard and load previously saved data.
    private Leaderboard(Context context) {
        appContext = context.getApplicationContext();
        leaderboard = new ArrayList<>();
        colorStringList = new ArrayList<>();
        loadFromSP();
    }

    // Return the single instance of the leaderboard.
    public static Leaderboard getInstance(Context context) {
        if (instance == null) {
            instance = new Leaderboard(context);
        }
        return instance;
    }

    // Add a new player, sort the leaderboard and save the updated data.
    public void updateLeaderboard(Player newPlayer, String saveColorStr) {
        leaderboard.add(newPlayer);
        colorStringList.add(saveColorStr);

        sortTwoListByScoreDesc();

        // Remove players outside the top five positions.
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
            colorStringList.remove(colorStringList.size() - 1);
        }

        saveToSP();
    }

    // Return a copy of the leaderboard to prevent external modification.
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    // Save player names, scores and avatar colors using SharedPreferences.
    private void saveToSP() {
        SharedPreferences sp = appContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        for (int i = 0; i < MAX_LEADERBOARD_SIZE; i++) {
            if (i < leaderboard.size()) {
                Player p = leaderboard.get(i);
                editor.putString("name_" + i, p.getPlayerName());
                editor.putInt("score_" + i, p.getPlayerScore());
                editor.putString("color_" + i, colorStringList.get(i));
            } else {
                // Remove outdated entries when fewer than five players are stored.
                editor.remove("name_" + i);
                editor.remove("score_" + i);
                editor.remove("color_" + i);
            }
        }
        editor.apply();
    }

    // Load saved player information when the leaderboard is initialized.
    private void loadFromSP() {
        SharedPreferences sp = appContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        leaderboard.clear();
        colorStringList.clear();

        for (int i = 0; i < MAX_LEADERBOARD_SIZE; i++) {
            String name = sp.getString("name_" + i, null);
            int score = sp.getInt("score_" + i, -1);
            String colorStr = sp.getString("color_" + i, null);

            if (name != null && score != -1 && colorStr != null) {
                // Restore the player's avatar using the saved color.
                Drawable avatar = getDrawableByColor(colorStr);
                Player player = new Player(name, avatar, score);
                leaderboard.add(player);
                colorStringList.add(colorStr);
            }
        }
    }

    // Get the drawable resource corresponding to an avatar color.
    private Drawable getDrawableByColor(String color) {
        int resId;
        if ("Grey".equals(color)) resId = R.drawable.img_grey_mole;
        else if ("Blue".equals(color)) resId = R.drawable.img_blue_mole;
        else if ("Orange".equals(color)) resId = R.drawable.img_orange_mole;
        else if ("Green".equals(color)) resId = R.drawable.img_green_mole;
        else if ("Purple".equals(color)) resId = R.drawable.img_purple_mole;
        else if ("Pink".equals(color)) resId = R.drawable.img_pink_mole;
        else return null;

        return appContext.getDrawable(resId);
    }

    // Sort players by score in descending order while keeping avatar colors aligned.
    private void sortTwoListByScoreDesc() {
        int n = leaderboard.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                Player p1 = leaderboard.get(j);
                Player p2 = leaderboard.get(j + 1);

                if (p1.getPlayerScore() < p2.getPlayerScore()) {
                    Collections.swap(leaderboard, j, j + 1);
                    Collections.swap(colorStringList, j, j + 1);
                }
            }
        }
    }
}
