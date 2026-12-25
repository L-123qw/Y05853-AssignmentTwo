# Whack-A-Mole (COMPX202 Assignment Two)

Android version of the classic Whack-a-Mole arcade game, written in Java.

## What it does

- **Main menu** – banner, "Play Game" and "Leaderboard" buttons.
- **Game** – a 3×3 grid of holes. A mole pops up in a random hole every 0.8 s and
  the round lasts 30 seconds; tapping the mole scores a point.
- **Player** – after the round the player enters a name and picks one of six
  mole avatar colours.
- **Leaderboard** – the five best scores, highest first.

## Structure

| Class | Role |
| --- | --- |
| `MainActivity` | menu, starts the other screens |
| `GameActivity` | builds the grid, hands the hole views to `GameLogic` |
| `GameLogic` | mole `Handler` loop, `CountDownTimer`, scoring |
| `Mole` | one hole: its index, `ImageView` and whether it is up |
| `PlayerActivity` | name + avatar form, submits the score |
| `Player` | name, avatar `Drawable`, score |
| `Leaderboard` | singleton holding the top five `Player`s |
| `LeaderboardActivity` | fills the five rows from the leaderboard |

`Leaderboard` is a singleton (`getInstance()`), which is the design pattern this
assignment experiments with: every screen that needs the scores shares the same
instance, so the list survives while the app is running.

## Running it

Open the project in Android Studio and run the `app` configuration on an emulator
or device (min SDK 24). To build from the command line:

```
./gradlew assembleDebug
```

The debug APK ends up in `app/build/outputs/apk/debug/`.
