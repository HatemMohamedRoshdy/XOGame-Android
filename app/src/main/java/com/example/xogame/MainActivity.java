
package com.example.xogame;

import android.graphics.Color;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Board board = new Board();
    private Button[] buttons = new Button[9];

    private TextView tvStatus;
    private TextView tvXWins;
    private TextView tvOWins;
    private TextView tvDraws;

    private char current = 'X';
    private boolean gameOver = false;

    // Score counters
    private int xWins = 0;
    private int oWins = 0;
    private int draws = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);

        // Connect Score TextViews
        tvXWins = findViewById(R.id.tvXWins);
        tvOWins = findViewById(R.id.tvOWins);
        tvDraws = findViewById(R.id.tvDraws);

        int[] ids = {
                R.id.b0, R.id.b1, R.id.b2,
                R.id.b3, R.id.b4, R.id.b5,
                R.id.b6, R.id.b7, R.id.b8
        };

        for (int i = 0; i < 9; i++) {
            buttons[i] = findViewById(ids[i]);

            setCellColor(buttons[i], Color.BLACK);

            final int index = i;
            buttons[i].setOnClickListener(v -> onCellClick(index));
        }

        findViewById(R.id.btnRestart)
                .setOnClickListener(v -> restart());

        findViewById(R.id.btnResetScore)
                .setOnClickListener(v -> resetScore());

        updateScore();
    }

    private void onCellClick(int index) {

        if (gameOver) return;

        if (!board.place(index, current)) return;

        buttons[index].setText(String.valueOf(current));

        buttons[index].setTextColor(
                current == 'X'
                        ? Color.CYAN
                        : Color.parseColor("#FF5252")
        );

        // Check winner
        if (board.checkWin(current)) {

            tvStatus.setText("Player " + current + " wins!");
            gameOver = true;

            if (current == 'X') {
                xWins++;
            } else {
                oWins++;
            }

            updateScore();

            for (int i : board.getWinningLine()) {
                setCellColor(buttons[i], Color.GREEN);
            }

        }

        // Check draw
        else if (board.isFull()) {

            tvStatus.setText("Draw!");
            gameOver = true;

            draws++;

            updateScore();

        }

        // Switch player
        else {

            current = (current == 'X') ? 'O' : 'X';

            tvStatus.setText("Player " + current + "'s turn");
        }
    }

    // Update Score Board
    private void updateScore() {

        tvXWins.setText("X Wins: " + xWins);
        tvOWins.setText("O Wins: " + oWins);
        tvDraws.setText("Draws: " + draws);
    }

    // Restart current round only
    private void restart() {

        board.reset();

        for (Button b : buttons) {
            b.setText("");
            setCellColor(b, Color.BLACK);
        }

        current = 'X';
        gameOver = false;

        tvStatus.setText("Player X's turn");
    }

    // Reset all scores
    private void resetScore() {

        xWins = 0;
        oWins = 0;
        draws = 0;

        updateScore();

        restart();
    }

    private void setCellColor(Button b, int color) {

        b.setBackgroundTintList(
                ColorStateList.valueOf(color)
        );
    }
}