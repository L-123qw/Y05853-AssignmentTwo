package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main menu: the banner, a button to play and a button to view the leaderboard.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
