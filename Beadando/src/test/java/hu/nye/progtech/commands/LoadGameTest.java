package hu.nye.progtech.commands;

import hu.nye.progtech.engine.LocateSaveFolder;
import hu.nye.progtech.map.MapVO;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;

import java.io.ByteArrayInputStream;

import static org.mockito.Mockito.*;

class LoadGameTest {

    @Test
    void shouldLoadSelectedMap() {

        MapVO mapVO = mock(MapVO.class);

        System.setIn(new ByteArrayInputStream("1\n".getBytes()));

        try (MockedConstruction<LocateSaveFolder> mocked =
                     mockConstruction(LocateSaveFolder.class,
                             (mock, context) -> {
                                 when(mock.getSavedGame(0))
                                         .thenReturn("map1.txt");
                             })) {

            LoadGame loadGame = new LoadGame();

            loadGame.LoadGame(mapVO);

            verify(mapVO).setupMap(anyString());
        }
    }
}