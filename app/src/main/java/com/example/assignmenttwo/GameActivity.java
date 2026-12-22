
package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;
    private final Handler uiHandler = new Handler();

    // Prevents the app from navigating to PlayerActivity more than once.
    private boolean hasNavigated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Initialize the timer and score display.
        TextView tvTimer = findViewById(R.id.tv_timer_text);
        TextView tvScore = findViewById(R.id.tv_score_text);

        // Find all nine mole holes and store their ImageViews.
        ArrayList<ImageView> holeViews = new ArrayList<>();
        holeViews.add(findViewById(R.id.iv_without_mole_01));
        holeViews.add(findViewById(R.id.iv_without_mole_02));
        holeViews.add(findViewById(R.id.iv_without_mole_03));
        holeViews.add(findViewById(R.id.iv_without_mole_04));
        holeViews.add(findViewById(R.id.iv_without_mole_05));
        holeViews.add(findViewById(R.id.iv_without_mole_06));
        holeViews.add(findViewById(R.id.iv_without_mole_07));
        holeViews.add(findViewById(R.id.iv_without_mole_08));
        holeViews.add(findViewById(R.id.iv_without_mole_09));

        // Create the game logic controller.
        gameLogic = new GameLogic(this, holeViews, tvScore, tvTimer);

        // Set click listeners for all mole holes.
        for (int i = 0; i < holeViews.size(); i++) {
            final int idx = i;
            holeViews.get(i).setOnClickListener(v -> gameLogic.whackMole(idx));
        }

        // Start the game and monitor its completion.
        gameLogic.startGame();
        checkGameOver();
    }

    // Checks whether the game has finished.
    private void checkGameOver() {
        uiHandler.postDelayed(() -> {
            if (gameLogic.getIsGameRunning()) {
                checkGameOver();
            } else if (!hasNavigated) {
                hasNavigated = true;

                // Pass the final score to PlayerActivity.
                int finalScore = gameLogic.getCurrentScore();
                Intent intent = new Intent(GameActivity.this, PlayerActivity.class);
                intent.putExtra("FINAL_SCORE", finalScore);
                startActivity(intent);
                finish();
            }
        }, 200);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Remove pending callbacks and release game resources.
        uiHandler.removeCallbacksAndMessages(null);

        if (gameLogic != null) {
            gameLogic.destroy();
        }
    }
}
