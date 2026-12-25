package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * The game screen. All of the timing and scoring is delegated to GameLogic;
 * this class just collects the nine hole views and starts a round.
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_01));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_02));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_03));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_04));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_05));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_06));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_07));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_08));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_09));

        TextView scoreText = (TextView) findViewById(R.id.tv_score_text);
        TextView timerText = (TextView) findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop the Handler and the CountDownTimer if the player leaves early.
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
