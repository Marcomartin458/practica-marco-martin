package videojuegos.src.test.java.videojuegos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import videojuegos.src.main.java.videojuegos.GameDatabase;
import videojuegos.src.main.java.videojuegos.Videojuego;

import static org.junit.jupiter.api.Assertions.*;

class GameDatabaseTest {
    private GameDatabase gameDatabase;

    @BeforeEach
    void setUp() {
        gameDatabase = new GameDatabase();
        gameDatabase.addGame(new Videojuego(1, "Manolo", "terror",5.23));
        gameDatabase.addGame(new Videojuego(2, "warro", "comedia",9.64));
        gameDatabase.addGame(new Videojuego(3, "Mono", "amor",2.67));

    }
    @Test
    void addGame() {
        gameDatabase.addGame(new Videojuego(4,"AMor","joder",4.78));
        assertEquals(4, gameDatabase.getTotalGames());
    }
    @Test
    void removeGame() {

    }
}