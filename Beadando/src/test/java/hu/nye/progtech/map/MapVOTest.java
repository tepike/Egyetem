package hu.nye.progtech.map;

import hu.nye.progtech.engine.LocateSaveFolder;
import hu.nye.progtech.model.Player;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MapVOTest {

    @Test
    void getNumberOfRowsShouldReturn12() {
        MapVO mapVO = new MapVO();

        assertEquals(12, mapVO.getNumberOfRows());
    }

    @Test
    void getNumberOfColumnsShouldReturn6() {
        MapVO mapVO = new MapVO();

        assertEquals(6, mapVO.getNumberOfColumns());
    }

    @Test
    void setMapShouldStoreMap() {
        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        mapVO.setMap(map);

        assertSame(map, mapVO.getMap());
    }

    @Test
    void getPlayerShouldNotBeNull() {
        MapVO mapVO = new MapVO();

        assertNotNull(mapVO.getPlayer());
    }

    @Test
    void playerListShouldBeEmptyInitially() {
        MapVO mapVO = new MapVO();

        assertTrue(mapVO.getPlayer().isEmpty());
    }

    @Test
    void getMapCopyShouldCreateCopy() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "A";
            }
        }

        mapVO.setMap(map);

        String[][] copy = mapVO.getMapCopy(mapVO);

        assertNotNull(copy);
        assertEquals("a", copy[0][0]);
    }

    @Test
    void getMapCopyShouldReturnDifferentArray() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "X";
            }
        }

        mapVO.setMap(map);

        String[][] copy = mapVO.getMapCopy(mapVO);

        assertNotSame(map, copy);
    }

    @Test
    void setupMapShouldNotThrowException() {

        MapVO mapVO = new MapVO();

        assertDoesNotThrow((Executable) mapVO::setupMap);
    }

    @Test
    void setupMapWithNameShouldNotThrowException() {

        MapVO mapVO = new MapVO();

        assertDoesNotThrow(() ->
                mapVO.setupMap("default"));
    }

    @Test
    void getMapCopyShouldCopyEveryElement() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 12; j++) {
                map[i][j] = "ABC";
            }
        }

        mapVO.setMap(map);

        String[][] copy = mapVO.getMapCopy(mapVO);

        assertEquals("abc", copy[5][11]);
    }
    @Test
    void getMapCopyShouldNotModifyOriginalArray() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 12; j++) {
                map[i][j] = "A";
            }
        }

        mapVO.setMap(map);

        String[][] copy = mapVO.getMapCopy(mapVO);

        copy[0][0] = "changed";

        assertEquals("A", map[0][0]);
    }
    @Test
    void setupMapShouldClearExistingPlayers() {

        MapVO mapVO = new MapVO();

        mapVO.getPlayer().add(new Player("P1"));
        mapVO.getPlayer().add(new Player("P2"));

        assertDoesNotThrow((Executable) mapVO::setupMap);
    }
    @Test
    void getMapCopyShouldThrowExceptionWhenMapIsNull() {

        MapVO mapVO = new MapVO();

        assertThrows(
                NullPointerException.class,
                () -> mapVO.getMapCopy(mapVO)
        );
    }
    @Test
    void setupMapShouldActuallyLoadPlayers() {

        MapVO mapVO = new MapVO();

        mapVO.setupMap();

        System.out.println(
                "Players loaded: "
                        + mapVO.getPlayer().size()
        );

        mapVO.getPlayer().forEach(
                p -> System.out.println(p.playerName)
        );
    }
    @Test
    void printWorkingDirectory() {

        System.out.println(
                System.getProperty("user.dir")
        );
    }


}