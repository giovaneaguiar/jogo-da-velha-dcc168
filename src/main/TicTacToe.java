package main;

public class TicTacToe {
    private char[] board;
    private char currentPlayer;
    private boolean gameActive;

    public TicTacToe() {
        board = new char[10];
        for (int i = 1; i <= 9; i++) board[i] = '-';
        currentPlayer = 'X';
        gameActive = true;
    }

    public String makeMove(int position, char player) {
        if (position < 1 || position > 9) return "Erro: Posição inválida (deve estar entre 1 e 9)";
        if (board[position] != '-') return "Erro: Célula já ocupada";
        if (!gameActive) return "Erro: Jogo já finalizado";
        if (player != currentPlayer) return "Erro: Sequência inválida";

        board[position] = player;

        if (checkWin()) {
            gameActive = false;
            return "Status: " + player + " VENCEU";
        }

        if (isBoardFull()) {
            gameActive = false;
            return "Status: EMPATE";
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return "Status: Em progresso";
    }

    public boolean checkWin() {
        int[][] winConditions = {{1,2,3},{4,5,6},{7,8,9},{1,4,7},{2,5,8},{3,6,9},{1,5,9},{3,5,7}};
        for (int[] c : winConditions) {
            if (board[c[0]] != '-' && board[c[0]] == board[c[1]] && board[c[1]] == board[c[2]]) return true;
        }
        return false;
    }

    public boolean isBoardFull() {
        for (int i = 1; i <= 9; i++) if (board[i] == '-') return false;
        return true;
    }

    public char getCurrentPlayer() { return currentPlayer; }
    public char[] getBoard() { return board; }
}