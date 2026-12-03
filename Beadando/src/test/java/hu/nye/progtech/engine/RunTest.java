package hu.nye.progtech.engine;

import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Player;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RunTest {

    @Test
    void constructorShouldCreateRunObject() {

        MapVO mapVO = new MapVO();

        Run run = new Run(mapVO);

        assertNotNull(run);
    }

    @Test
    void getMapVOShouldReturnSameReference() {

        MapVO mapVO = new MapVO();

        Run run = new Run(mapVO);

        assertSame(mapVO, run.getMapVO());
    }

    @Test
    void getPlayerShouldNotReturnNull() {

        MapVO mapVO = new MapVO();

        Run run = new Run(mapVO);

        assertNotNull(run.getPlayer());
    }

    @Test
    void getPlayerShouldReturnList() {

        MapVO mapVO = new MapVO();

        Run run = new Run(mapVO);

        List<Player> players = run.getPlayer();

        assertNotNull(players);
    }

    @Test
    void constructorShouldInitializeMapVO() {

        MapVO mapVO = new MapVO();

        Run run = new Run(mapVO);

        assertNotNull(run.getMapVO());
    }
}