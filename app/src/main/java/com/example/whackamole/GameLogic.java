package com.example.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Runs one round of Whack-a-Mole: it decides when a mole pops up, counts the
 * thirty seconds down and keeps the score. The activity only builds the screen
 * and hands over the nine hole ImageViews, so none of the timing code has to
 * live in the Activity.
 */
public class GameLogic implements View.OnClickListener {

    private static final long MOLE_DISPLAY_TIME = 800;   // how long a mole stays up
    private static final long GAME_DURATION = 30000;     // a round lasts 30 seconds

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;
    private TextView scoreText;
    private TextView timerText;
    private boolean isGameRunning;
    private Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreText = scoreText;
        this.timerText = timerText;
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.random = new Random();
        this.moles = new ArrayList<>();
        this.currentMoleIndex = -1;

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            // GameLogic listens to the holes itself, so the Activity never has
            // to know how a hit is scored.
            mole.getImageView().setOnClickListener(this);
            moles.add(mole);
        }
    }

    /**
     * Clears the previous round and starts both the clock and the mole loop.
     */
    public void startGame() {
        stopGame();

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;

        updateScoreText();
        timerText.setText(context.getString(R.string.timer_label, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) Math.ceil(millisUntilFinished / 1000.0);
                timerText.setText(context.getString(R.string.timer_label, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerText.setText(context.getString(R.string.timer_label, timeRemaining));
                isGameRunning = false;
                stopMoleLoop();
                hideMole();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
                context.startActivity(intent);

                // Leaving the game activity behind keeps the back stack tidy:
                // back from the score screen goes straight to the main menu.
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };
        gameTimer.start();
    }

    /**
     * Cancels the round. Called when the activity is destroyed so no callback
     * can touch a screen that is already gone.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                int nextIndex = random.nextInt(moles.size());
                // Avoid the same hole twice in a row, otherwise the mole looks
                // like it never moved.
                if (nextIndex == currentMoleIndex) {
                    nextIndex = (nextIndex + 1) % moles.size();
                }

                hideMole();
                showMole(nextIndex);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME);
    }

    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    private void showMole(int index) {
        Mole mole = moles.get(index);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        mole.setVisible(true);
        currentMoleIndex = index;
    }

    private void hideMole() {
        if (currentMoleIndex == -1) {
            return;
        }
        Mole mole = moles.get(currentMoleIndex);
        mole.getImageView().setImageResource(R.drawable.img_without_mole);
        mole.setVisible(false);
        currentMoleIndex = -1;
    }

    private void updateScoreText() {
        scoreText.setText(context.getString(R.string.score_label, currentScore));
    }

    /**
     * A tap only counts when it lands on the hole the mole is in. After a hit
     * the next mole is scheduled almost straight away, otherwise the player
     * would sit waiting for the rest of the display time.
     */
    @Override
    public void onClick(View view) {
        if (!isGameRunning) {
            return;
        }

        for (Mole mole : moles) {
            if (mole.getImageView() == view && mole.isVisible()) {
                currentScore++;
                updateScoreText();
                hideMole();

                moleHandler.removeCallbacks(moleRunnable);
                moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME / 4);
                return;
            }
        }
    }
}
