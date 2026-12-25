package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Shows the five leaderboard rows that the XML provides. Rows without a player
 * are hidden, so a fresh install only shows the heading.
 */
public class LeaderboardActivity extends AppCompatActivity {

    private static final int NUMBER_OF_ROWS = 5;

    private static final int[] ROW_IDS = {
            R.id.row_leaderboard_1,
            R.id.row_leaderboard_2,
            R.id.row_leaderboard_3,
            R.id.row_leaderboard_4,
            R.id.row_leaderboard_5
    };

    private static final int[] AVATAR_IDS = {
            R.id.iv_leaderboard_avatar1,
            R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    private static final int[] NAME_IDS = {
            R.id.tv_leaderboard_name1,
            R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    private static final int[] SCORE_IDS = {
            R.id.tv_leaderboard_score1,
            R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < NUMBER_OF_ROWS; i++) {
            LinearLayout row = (LinearLayout) findViewById(ROW_IDS[i]);

            if (i >= players.size()) {
                row.setVisibility(View.GONE);
                continue;
            }

            Player player = players.get(i);
            ImageView avatar = (ImageView) findViewById(AVATAR_IDS[i]);
            TextView name = (TextView) findViewById(NAME_IDS[i]);
            TextView score = (TextView) findViewById(SCORE_IDS[i]);

            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.scored_label, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
