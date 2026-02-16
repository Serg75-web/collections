import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameTest {

    @Test
    public void ifPlayer2Wins() {

        Game game = new Game();

        Player Mike = new Player(15, "Mike", 265);
        Player Fred = new Player(18, "Fred", 741);

        game.register(Mike);
        game.register(Fred);

        int expected = 2;
        int actual = game.round("Mike", "Fred");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void ifPlayer1Wins() {

        Game game = new Game();

        Player George = new Player(24, "George", 1065);
        Player Serge = new Player(98, "Serge", 741);

        game.register(George);
        game.register(Serge);

        int expected = 1;
        int actual = game.round("George", "Serge");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void ifPlayersEqual() {

        Game game = new Game();

        Player Donald = new Player(78, "Donald", 2097);
        Player John = new Player(129, "John", 2097);

        game.register(Donald);
        game.register(John);

        int expected = 0;
        int actual = game.round("Donald", "John");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void ifSecondPlayerNotRegistered() {

        Game game = new Game();

        Player Mary = new Player(7, "Mary", 20987);
        Player Julia = new Player(16, "Julia", 45671);

        game.register(Mary);

        Assertions.assertThrows(NotRegisteredException.class, () ->
                game.round("Julia", "Mary"));
    }

    @Test
    public void ifFirstPlayerNotRegistered() {

        Game game = new Game();

        Player Mary = new Player(7, "Mary", 20987);
        Player Julia = new Player(16, "Julia", 45671);

        game.register(Julia);

        Assertions.assertThrows(NotRegisteredException.class, () ->
                game.round("Julia", "Mary"));
    }


    @Test
    public void ifTwoPlayerNotRegistered() {

        Game game = new Game();

        Player Mary = new Player(7, "Mary", 20987);
        Player Julia = new Player(16, "Julia", 45671);
        Player Fred = new Player(5, "Fred", 8736);

        game.register(Fred);

        Assertions.assertThrows(NotRegisteredException.class, () ->
                game.round("Mary", "Julia"));
    }


}
