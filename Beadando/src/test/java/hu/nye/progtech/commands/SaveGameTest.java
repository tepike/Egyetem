package hu.nye.progtech.commands;

import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Player;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class SaveGameTest {

    @Test
    void saveDefaultGameShouldNotThrowException() {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "0";
            }
        }

        doNothing().when(mapVO).setupMap();
        when(mapVO.getMap()).thenReturn(map);

        SaveGame saveGame = new SaveGame();

        assertDoesNotThrow(() ->
                saveGame.saveDefaultGame(mapVO));
    }

    @Test
    void saveDefaultGameShouldCallSetupMap() throws FileNotFoundException {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        when(mapVO.getMap()).thenReturn(map);

        SaveGame saveGame = new SaveGame();

        saveGame.saveDefaultGame(mapVO);

        verify(mapVO).setupMap();
    }

    @Test
    void saveGameShouldNotThrowException() {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "0";
            }
        }

        Player player1 = mock(Player.class);
        Player player2 = mock(Player.class);

        player1.playerName = "Player1";
        player2.playerName = "Player2";

        when(player1.getExitX()).thenReturn(0);
        when(player1.getExitY()).thenReturn(3);

        when(player2.getExitX()).thenReturn(11);
        when(player2.getExitY()).thenReturn(1);

        List<Player> players = new LinkedList<>();
        players.add(player1);
        players.add(player2);

        when(mapVO.getMap()).thenReturn(map);
        when(mapVO.getPlayer()).thenReturn(players);

        SaveGame saveGame = new SaveGame();

        assertDoesNotThrow(() ->
                saveGame.saveGame(mapVO, "testsave"));
    }

    @Test
    void saveGameShouldReadMapData() throws FileNotFoundException {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        Player player1 = mock(Player.class);
        Player player2 = mock(Player.class);

        player1.playerName = "Player1";
        player2.playerName = "Player2";

        when(player1.getExitX()).thenReturn(0);
        when(player1.getExitY()).thenReturn(3);

        when(player2.getExitX()).thenReturn(11);
        when(player2.getExitY()).thenReturn(1);

        List<Player> players = new LinkedList<>();
        players.add(player1);
        players.add(player2);

        when(mapVO.getMap()).thenReturn(map);
        when(mapVO.getPlayer()).thenReturn(players);

        SaveGame saveGame = new SaveGame();

        saveGame.saveGame(mapVO, "testsave");

        verify(mapVO).getMap();
        verify(mapVO).getPlayer();
    }

    @Test
    void saveGameShouldHandlePlayerData() throws FileNotFoundException {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        Player player1 = mock(Player.class);
        Player player2 = mock(Player.class);

        player1.playerName = "Player1";
        player2.playerName = "Player2";

        when(player1.getExitX()).thenReturn(0);
        when(player1.getExitY()).thenReturn(3);

        when(player2.getExitX()).thenReturn(11);
        when(player2.getExitY()).thenReturn(1);

        List<Player> players = new LinkedList<>();
        players.add(player1);
        players.add(player2);

        when(mapVO.getMap()).thenReturn(map);
        when(mapVO.getPlayer()).thenReturn(players);

        SaveGame saveGame = new SaveGame();

        saveGame.saveGame(mapVO, "testsave");

        verify(player1, atLeastOnce()).getExitX();
        verify(player1, atLeastOnce()).getExitY();

        verify(player2, atLeastOnce()).getExitY();
    }

    @Test
    void saveGameObjectShouldBeCreated() {

        SaveGame saveGame = new SaveGame();

        assertNotNull(saveGame);
    }
}