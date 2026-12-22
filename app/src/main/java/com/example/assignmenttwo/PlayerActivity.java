
package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;

public class PlayerActivity extends AppCompatActivity {

    private EditText etName;
    private RadioGroup rgAvatar;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // Initialize the player name input and avatar selection controls.
        etName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);
        TextView tvScore = findViewById(R.id.tv_playerscore);

        // Retrieve and display the final score from GameActivity.
        finalScore = getIntent().getIntExtra("FINAL_SCORE", 0);
        tvScore.setText("Score: " + finalScore);
    }

    // Validate the player's information and submit the result.
    public void onClickSubmit(View v) {
        String playerName = etName.getText().toString().trim();

        // Check that the player has entered a name.
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check that an avatar color has been selected.
        int selectedId = rgAvatar.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please choose avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        // Identify the selected avatar color.
        String avatarColor = "";
        if (selectedId == R.id.rb_grey) avatarColor = "Grey";
        else if (selectedId == R.id.rb_blue) avatarColor = "Blue";
        else if (selectedId == R.id.rb_orange) avatarColor = "Orange";
        else if (selectedId == R.id.rb_green) avatarColor = "Green";
        else if (selectedId == R.id.rb_purple) avatarColor = "Purple";
        else if (selectedId == R.id.rb_pink) avatarColor = "Pink";

        // Create a player object using the submitted information.
        Drawable avatarDraw = getDrawableByColor(avatarColor);
        Player newPlayer = new Player(playerName, avatarDraw, finalScore);

        // Update the leaderboard with the new player's result.
        Leaderboard lb = Leaderboard.getInstance(this);
        lb.updateLeaderboard(newPlayer, avatarColor);

        // Navigate to the leaderboard after submission.
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }

    // Return the drawable resource associated with the selected avatar color.
    private Drawable getDrawableByColor(String color) {
        int resId;
        if ("Grey".equals(color)) resId = R.drawable.img_grey_mole;
        else if ("Blue".equals(color)) resId = R.drawable.img_blue_mole;
        else if ("Orange".equals(color)) resId = R.drawable.img_orange_mole;
        else if ("Green".equals(color)) resId = R.drawable.img_green_mole;
        else if ("Purple".equals(color)) resId = R.drawable.img_purple_mole;
        else if ("Pink".equals(color)) resId = R.drawable.img_pink_mole;
        else return null;

        return AppCompatResources.getDrawable(this, resId);
    }
}
