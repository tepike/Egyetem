package hu.nye.progtech.engine;

import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JatekMezoTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void modellsShouldContainSixElements() {
        assertEquals(6, JatekMezo.modells.length);
    }

    @Test
    void horizontalPositionsShouldContainTwelveElements() {
        assertEquals(12, JatekMezo.positionHorizontal.length);
    }

    @Test
    void verticalPositionsShouldContainSixElements() {
        assertEquals(6, JatekMezo.positionVertical.length);
    }

    @Test
    void printMapShouldNotThrowException() {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        when(mapVO.getMap()).thenReturn(map);
        when(mapVO.getNumberOfRows()).thenReturn(12);
        when(mapVO.getNumberOfColumns()).thenReturn(6);

        Player p1 = new Player("P1");
        p1.setExitY(0);

        Player p2 = new Player("P2");
        p2.setExitY(5);

        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);

        JatekMezo jatekMezo = new JatekMezo();

        assertDoesNotThrow(() ->
                jatekMezo.printMap(mapVO, players));
    }

    @Test
    void printMapShouldPrintColumnHeaders() {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        when(mapVO.getMap()).thenReturn(map);
        when(mapVO.getNumberOfRows()).thenReturn(12);
        when(mapVO.getNumberOfColumns()).thenReturn(6);

        Player p1 = new Player("P1");
        Player p2 = new Player("P2");

        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);

        new JatekMezo().printMap(mapVO, players);

        String result = output.toString();

        assertTrue(result.contains("A"));
        assertTrue(result.contains("L"));
    }

    @Test
    void printMapShouldPrintRowHeaders() {

        MapVO mapVO = mock(MapVO.class);

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        when(mapVO.getMap()).thenReturn(map);
        when(mapVO.getNumberOfRows()).thenReturn(12);
        when(mapVO.getNumberOfColumns()).thenReturn(6);

        Player p1 = new Player("P1");
        Player p2 = new Player("P2");

        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);

        new JatekMezo().printMap(mapVO, players);

        String result = output.toString();

        assertTrue(result.contains("1"));
        assertTrue(result.contains("6"));
    }

    @Test
    void firstHorizontalPositionShouldBeA() {
        assertEquals("A", JatekMezo.positionHorizontal[0]);
    }

    @Test
    void lastHorizontalPositionShouldBeL() {
        assertEquals("L", JatekMezo.positionHorizontal[11]);
    }

    @Test
    void firstVerticalPositionShouldBeOne() {
        assertEquals("1", JatekMezo.positionVertical[0]);
    }

    @Test
    void lastVerticalPositionShouldBeSix() {
        assertEquals("6", JatekMezo.positionVertical[5]);
    }
}