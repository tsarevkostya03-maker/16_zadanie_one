import org.example.Game;
import org.example.NotRegisteredException;
import org.example.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GameTest {
    private Game game;
    private Player player1;
    private Player player2;
    private Player player3;

    @BeforeEach
    void setUp() {
        game = new Game();
        player1 = new Player(1, "Алексей", 100);
        player2 = new Player(2, "Борис", 80);
        player3 = new Player(3, "Владимир", 100);
    }

    @Test
    void shouldRegisterPlayer() {
        game.register(player1);
        assertEquals(1, game.getPlayers().size());
        assertEquals(player1, game.getPlayers().get(0));
    }

    @Test
    void shouldNotRegisterDuplicatePlayer() {
        game.register(player1);
        game.register(player1); // попытка повторной регистрации
        assertEquals(1, game.getPlayers().size());
    }

    @Test
    void shouldReturn1WhenFirstPlayerWins() {
        game.register(player1);
        game.register(player2);
        assertEquals(1, game.round("Алексей", "Борис"));
    }

    @Test
    void shouldReturn2WhenSecondPlayerWins() {
        game.register(player1);
        game.register(player2);
        assertEquals(2, game.round("Борис", "Алексей"));
    }

    @Test
    void shouldReturn0WhenDraw() {
        game.register(player1);
        game.register(player3);
        assertEquals(0, game.round("Алексей", "Владимир"));
    }

    @Test
    void shouldThrowExceptionWhenFirstPlayerNotRegistered() {
        game.register(player2);
        NotRegisteredException exception = assertThrows(
                NotRegisteredException.class,
                () -> game.round("Алексей", "Борис")
        );
        assertEquals("Игрок с именем 'Алексей' не зарегистрирован", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenSecondPlayerNotRegistered() {
        game.register(player1);
        NotRegisteredException exception = assertThrows(
                NotRegisteredException.class,
                () -> game.round("Алексей", "Борис")
        );
        assertEquals("Игрок с именем 'Борис' не зарегистрирован", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenBothPlayersNotRegistered() {
        NotRegisteredException exception = assertThrows(
                NotRegisteredException.class,
                () -> game.round("Алексей", "Борис")
        );
        assertEquals("Игрок с именем 'Алексей' не зарегистрирован", exception.getMessage());
    }

    @Test
    void shouldRegisterMultiplePlayers() {
        game.register(player1);
        game.register(player2);
        game.register(player3);
        assertEquals(3, game.getPlayers().size());
    }

    @Test
    void shouldGetPlayersReturnCopy() {
        game.register(player1);
        List<Player> players = game.getPlayers();
        players.clear();
        assertEquals(1, game.getPlayers().size());
    }
}
