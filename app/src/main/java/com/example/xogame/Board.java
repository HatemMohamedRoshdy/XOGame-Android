package com.example.xogame;
public class Board {

    private char[] cells = new char[9]; // 9 خانات، كل خانة: ' ' أو 'X' أو 'O'
    private int[] winningLine = null;
    public Board() {
        reset();
    }

    // نفضّي اللوحة
    public void reset() {
        for (int i = 0; i < 9; i++) {
            cells[i] = ' ';
            winningLine = null;
        }
    }

    // نحط علامة في خانة. بترجع true لو نجحت، false لو الخانة مشغولة
    public boolean place(int index, char player) {
        if (cells[index] != ' ') {
            return false;
        }
        cells[index] = player;
        return true;
    }

    // هل اللاعب ده كسب؟
    public boolean checkWin(char p) {
        int[][] lines = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };
        for (int[] l : lines) {
            if (cells[l[0]] == p && cells[l[1]] == p && cells[l[2]] == p) {
                winningLine = l;   // نحفظ الخط الفايز
                return true;
            }
        }
        return false;
    }

    // هل اللوحة اتملت؟ (تعادل)
    public boolean isFull() {
        for (char c : cells) {
            if (c == ' ') return false;
        }
        return true;
    }
    public int[] getWinningLine() {
        return winningLine;
    }
}