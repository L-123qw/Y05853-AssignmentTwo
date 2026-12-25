package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Shown when the timer runs out. The player picks a name and an avatar colour,
 * then the score is pushed into the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Extra used by GameActivity to pass the score of the round just played. */
    public static final String EXTRA_SCORE = "extra_score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = (TextView) findViewById(R.id.tv_playerscore);
        et_playername = (EditText) findViewById(R.id.et_playername);
        rg_avatar = (RadioGroup) findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_label, finalScore));

        leaderboardInstance = Leaderboard.getInstance();
    }

    public void onClickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.name_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Player player = new Player(playerName, getSelectedAvatar(), finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /**
     * Grey is the fallback so a player who does not touch the radio buttons
     * still gets an avatar.
     */
    private Drawable getSelectedAvatar() {
        // The resource ids are not compile time constants, so this is an
        // if/else chain rather than a switch.
        int checkedId = rg_avatar.getCheckedRadioButtonId();

        if (checkedId == R.id.rb_blue) {
            return ContextCompat.getDrawable(this, R.drawable.img_blue_mole);
        } else if (checkedId == R.id.rb_orange) {
            return ContextCompat.getDrawable(this, R.drawable.img_orange_mole);
        } else if (checkedId == R.id.rb_green) {
            return ContextCompat.getDrawable(this, R.drawable.img_green_mole);
        } else if (checkedId == R.id.rb_purple) {
            return ContextCompat.getDrawable(this, R.drawable.img_purple_mole);
        } else if (checkedId == R.id.rb_pink) {
            return ContextCompat.getDrawable(this, R.drawable.img_pink_mole);
        }
        return ContextCompat.getDrawable(this, R.drawable.img_grey_mole);
    }
}
