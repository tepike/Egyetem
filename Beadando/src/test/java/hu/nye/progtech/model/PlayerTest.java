package hu.nye.progtech.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @BeforeEach
    void setUp() {
        Player.resetPlayer();
    }

    @Test
    void constructorShouldStoreName() {

        Player player = new Player("Pisti");

        assertEquals("Pisti", player.playerName);
    }

    @Test
    void getExitXShouldReturnStoredValue() {

        Player player = new Player("Pisti");

        player.setExitX(10);

        assertEquals(10, player.getExitX());
    }

    @Test
    void getExitYShouldReturnStoredValue() {

        Player player = new Player("Pisti");

        player.setExitY(5);

        assertEquals(5, player.getExitY());
    }

    @Test
    void exitXShouldBeChangeable() {

        Player player = new Player("Pisti");

        player.setExitX(1);
        player.setExitX(8);

        assertEquals(8, player.getExitX());
    }

    @Test
    void exitYShouldBeChangeable() {

        Player player = new Player("Pisti");

        player.setExitY(2);
        player.setExitY(7);

        assertEquals(7, player.getExitY());
    }

    @Test
    void playerIdShouldIncreaseWhenPlayerCreated() {

        new Player("Player1");

        assertEquals(2, Player.playerId);
    }

    @Test
    void playerIdShouldIncreaseForMultiplePlayers() {

        new Player("Player1");
        new Player("Player2");

        assertEquals(3, Player.playerId);
    }

    @Test
    void resetPlayerShouldResetPlayerId() {

        new Player("Player1");
        new Player("Player2");

        Player.resetPlayer();

        assertEquals(1, Player.playerId);
    }

    @Test
    void playerNameShouldAllowEmptyString() {

        Player player = new Player("");

        assertEquals("", player.playerName);
    }

    @Test
    void playerShouldBeCreatedSuccessfully() {

        Player player = new Player("Test");

        assertNotNull(player);
    }
}