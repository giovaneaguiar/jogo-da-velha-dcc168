package test; // Package mostrado no seu Project Explorer

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*; // Importação correta para JUnit 4

// Importando a classe do outro package
import main.TicTacToe;;

public class TicTacToeTest {
    private TicTacToe game;

    @Before // No JUnit 4 usa-se @Before em vez de @BeforeEach
    public void setUp() { // Deve ser public
        game = new TicTacToe();
    }

    @Test
    public void testCT1_JogadaInicialValida() { // Deve ser public
        assertEquals("Status: Em progresso", game.makeMove(5, 'X'));
    }

    @Test
    public void testCT3_VitoriaHorizontalX() {
        game.makeMove(1, 'X'); game.makeMove(4, 'O');
        game.makeMove(2, 'X'); game.makeMove(5, 'O');
        assertEquals("Status: X VENCEU", game.makeMove(3, 'X'));
    }

    @Test
    public void testCT6_EmpateReal() {
        int[] moves = {1, 2, 3, 5, 4, 6, 8, 7, 9};
        char[] players = {'X', 'O', 'X', 'O', 'X', 'O', 'X', 'O', 'X'};
        for(int i=0; i<8; i++) game.makeMove(moves[i], players[i]);
        assertEquals("Status: EMPATE", game.makeMove(9, 'X'));
    }

    @Test
    public void testCT7_CelulaOcupada() {
        game.makeMove(1, 'X');
        assertEquals("Erro: Célula já ocupada", game.makeMove(1, 'O'));
    }

    @Test
    public void testCT8_PosicaoInvalidaAbaixo() {
        assertEquals("Erro: Posição inválida (deve estar entre 1 e 9)", game.makeMove(0, 'X'));
    }

    @Test
    public void testCT15_JogadaAposFinalizacao() {
        game.makeMove(1, 'X'); game.makeMove(4, 'O');
        game.makeMove(2, 'X'); game.makeMove(5, 'O');
        game.makeMove(3, 'X'); // X Venceu
        assertEquals("Erro: Jogo já finalizado", game.makeMove(6, 'O'));
    }

    @Test
    public void testEstr_VitoriaDiagonalSecundaria() {
        game.makeMove(3, 'X'); game.makeMove(1, 'O');
        game.makeMove(5, 'X'); game.makeMove(2, 'O');
        assertEquals("Status: X VENCEU", game.makeMove(7, 'X'));
    }

    @Test
    public void testEstr_VitoriaVertical() {
        game.makeMove(2, 'X'); game.makeMove(1, 'O');
        game.makeMove(5, 'X'); game.makeMove(3, 'O');
        assertEquals("Status: X VENCEU", game.makeMove(8, 'X'));
    }

    @Test
    public void testEstr_ErroSequenciaO() {
        assertEquals("Erro: Sequência inválida", game.makeMove(1, 'O'));
    }

    @Test
    public void testGetCurrentPlayer_IniciaComX() {
        assertEquals('X', game.getCurrentPlayer());
    }

    @Test
    public void testGetCurrentPlayer_MudaAposJogada() {
        game.makeMove(1, 'X');
        assertEquals('O', game.getCurrentPlayer());
    }

    @Test
    public void testGetBoard_EstadoInicial() {
        char[] currentBoard = game.getBoard();
        assertNotNull(currentBoard);
        assertEquals(10, currentBoard.length);
        assertEquals('-', currentBoard[1]);
    }
}