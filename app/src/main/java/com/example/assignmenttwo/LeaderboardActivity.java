
package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    private ImageView[] avatars;
    private TextView[] nameTexts;
    private TextView[] scoreTexts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // Initialize the five avatar ImageViews.
        avatars = new ImageView[]{
                findViewById(R.id.iv_leaderboard_avatar1),
                findViewById(R.id.iv_leaderboard_avatar2),
                findViewById(R.id.iv_leaderboard_avatar3),
                findViewById(R.id.iv_leaderboard_avatar4),
                findViewById(R.id.iv_leaderboard_avatar5)
        };

        // Initialize the five player name TextViews.
        nameTexts = new TextView[]{
                findViewById(R.id.tv_leaderboard_name1),
                findViewById(R.id.tv_leaderboard_name2),
                findViewById(R.id.tv_leaderboard_name3),
                findViewById(R.id.tv_leaderboard_name4),
                findViewById(R.id.tv_leaderboard_name5)
        };

        // Initialize the five player score TextViews.
        scoreTexts = new TextView[]{
                findViewById(R.id.tv_leaderboard_score1),
                findViewById(R.id.tv_leaderboard_score2),
                findViewById(R.id.tv_leaderboard_score3),
                findViewById(R.id.tv_leaderboard_score4),
                findViewById(R.id.tv_leaderboard_score5)
        };

        // Load and display the saved leaderboard records.
        loadAndShowScores();
    }

    // Retrieve player records and update the leaderboard display.
    private void loadAndShowScores() {
        Leaderboard lb = Leaderboard.getInstance(this);
        ArrayList<Player> list = lb.getLeaderboard();

        for (int i = 0; i < avatars.length; i++) {
            if (i < list.size()) {
                Player record = list.get(i);
                nameTexts[i].setText(record.getPlayerName() + " scored:");
                scoreTexts[i].setText(String.valueOf(record.getPlayerScore()));
                avatars[i].setImageDrawable(record.getPlayerAvatar());
            } else {
                // Clear unused positions when fewer than five players exist.
                nameTexts[i].setText("");
                scoreTexts[i].setText("");
                avatars[i].setImageDrawable(null);
            }
        }
    }
}
