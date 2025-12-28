package com.example.androidcrestnuls;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {
    boolean turn = true;
    private static final int GRID_SIZE = 3;
    private Button[][] buttons = new Button[GRID_SIZE][GRID_SIZE];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        GridLayout gridLayout = new GridLayout(this);
        gridLayout.setRowCount(GRID_SIZE);
        gridLayout.setColumnCount(GRID_SIZE);

        // Відступи від країв екрану (можеш змінювати)
        int marginDp = 20;
        float density = getResources().getDisplayMetrics().density;
        int marginPx = (int) (marginDp * density);

        ConstraintLayout.LayoutParams gridParams = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.WRAP_CONTENT,
                ConstraintLayout.LayoutParams.WRAP_CONTENT
        );
        gridParams.topToTop = ConstraintLayout.LayoutParams.PARENT_ID;
        gridParams.startToStart = ConstraintLayout.LayoutParams.PARENT_ID;
        gridParams.topMargin = marginPx * 3;    // ≈60dp від верху
        gridParams.leftMargin = marginPx;       // ≈20dp зліва
        gridLayout.setLayoutParams(gridParams);

        // Розмір кнопки в пікселях
        int buttonSizeDp = 45;
        int buttonSizePx = (int) (buttonSizeDp * density);
        int buttonMarginDp = 8;
        int buttonMarginPx = (int) (buttonMarginDp * density);

        // Заповнюємо сітку кнопками
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                Button button = new Button(this);


                // Параметри для кожної кнопки
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = buttonSizePx;
                params.height = buttonSizePx;
                params.setMargins(buttonMarginPx, buttonMarginPx, buttonMarginPx, buttonMarginPx);

                // Центруємо текст (опціонально)
                button.setTextSize(24);

                final int r = row;
                final int c = col;
                button.setOnClickListener(v -> onCellClick(v, r, c));

                gridLayout.addView(button, params);
                buttons[row][col] = button;

                // Якщо треба — можеш додати обробник натискання
                // int finalRow = row;
                // int finalCol = col;
                // button.setOnClickListener(v -> Toast.makeText(this, finalRow + ":" + finalCol, Toast.LENGTH_SHORT).show());
            }
        }

        setContentView(gridLayout);
        }
    public void onCellClick(View v, int row, int col){
        Button b = (Button)v;
        if (!b.getText().toString().equals("")){
            Toast.makeText(this, "Point`s been already closed", Toast.LENGTH_LONG).show();
            return;
        }

        if (turn){
            b.setText("X");
        }
        else {
            b.setText("O");
        }


        if(checkWinner(row, col)){
            String winner = turn? "X":"O";
            Toast.makeText(this, "Победитель: " + winner, Toast.LENGTH_LONG).show();
            resetBoard();
            return;
        }
        if (isBoardFull()) {
            Toast.makeText(this, "Ничья!", Toast.LENGTH_LONG).show();
            resetBoard();
            return;
        }
        turn=!turn;
    }
    public boolean checkWinner(int row, int col){
        String playerSymbol = turn ? "X" : "O";

        boolean winRow = true;

        for(int c=0; c<GRID_SIZE; c++){
            if(!buttons[row][c].getText().toString().equals(playerSymbol)){
                winRow=false;
                break;
            }
        }

        boolean winCol = true;

        for(int r=0;r<GRID_SIZE; r++){
            if(!buttons[r][col].getText().toString().equals(playerSymbol)){
                winCol=false;
                break;
            }
        }

        boolean winDiag1 = true;
        boolean winDiag2 = true;
        if (row == col) {
            for (int i = 0; i < GRID_SIZE; i++) {
                if (!buttons[i][i].getText().toString().equals(playerSymbol)) {
                    winDiag1 = false;
                    break;
                }
            }
        } else {
            winDiag1 = false;
        }

        if (row + col == GRID_SIZE - 1) {
            for (int i = 0; i < GRID_SIZE; i++) {
                if (!buttons[i][GRID_SIZE - 1 - i].getText().toString().equals(playerSymbol)) {
                    winDiag2 = false;
                    break;
                }
            }
        } else {
            winDiag2 = false;
        }

        return winRow || winCol || winDiag1 || winDiag2;

    }
    private boolean isBoardFull() {
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                if (buttons[r][c].getText().toString().equals("")) return false;
            }
        }
        return true;
    }
    public void resetBoard(){
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                buttons[r][c].setText("");
            }
        }
        turn=true;
    }
    }


