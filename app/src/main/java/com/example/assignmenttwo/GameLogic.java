
package com.example.assignmenttwo;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    // Duration for which each mole remains on the screen.
    private static final long MOLE_DISPLAY_TIME = 800L;

    // Total duration of one game session (30 seconds).
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timeText;
    private boolean isGameRunning;
    private final Context context;

    // Initialize the game components and create a Mole object for each hole.
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timeText = timerText;
        this.currentScore = 0;
        this.timeRemaining = 30;
        this.isGameRunning = false;
        this.random = new Random();
        this.moleHandler = new Handler();

        moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }
    }

    // Reset the score and start the timer and mole display loop.
    public void startGame() {
        isGameRunning = true;
        currentScore = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    // Start the 30-second countdown timer.
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timeText.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                // Stop the game and hide all moles when the timer expires.
                isGameRunning = false;
                stopMoleLoop();
                hideAllMoles();
                timeText.setText("Timer: 0");
            }
        };
        gameTimer.start();
    }

    // Repeatedly display a randomly selected mole.
    public void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;

                hideAllMoles();

                // Select a random hole and display its mole.
                int rand = random.nextInt(moles.size());
                showMole(rand);

                // Schedule the next mole display.
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    // Remove pending callbacks to stop the mole display loop.
    public void stopMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    // Display a mole at the specified hole.
    public void showMole(int index) {
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    // Hide the mole at the specified hole.
    public void hideMole(int index) {
        Mole mole = moles.get(index);
        mole.setVisible(false);
        mole.getImageView().setImageResource(R.drawable.img_without_mole);
    }

    // Hide all moles on the screen.
    private void hideAllMoles() {
        for (Mole m : moles) {
            hideMole(m.getIndex());
        }
    }

    // Update the score displayed on the screen.
    public void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    // Check whether the selected mole can be hit and update the score.
    public boolean whackMole(int moleIndex) {
        if (!isGameRunning) {
            return false;
        }

        Mole m = moles.get(moleIndex);
        if (m.isVisible()) {
            currentScore++;
            updateScoreText();
            hideMole(moleIndex);
            return true;
        }
        return false;
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public boolean getIsGameRunning() {
        return isGameRunning;
    }

    // Stop all game activities and release pending resources.
    public void destroy() {
        isGameRunning = false;

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        stopMoleLoop();
        hideAllMoles();
    }
}
