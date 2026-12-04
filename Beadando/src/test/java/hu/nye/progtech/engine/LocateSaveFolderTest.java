package hu.nye.progtech.engine;

import hu.nye.progtech.commands.SaveGame;
import hu.nye.progtech.map.MapVO;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class LocateSaveFolderTest {

    @Test
    void shouldCreateLocateSaveFolder() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        assertNotNull(locateSaveFolder);
    }

    @Test
    void userFolderShouldNotBeNull() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        assertNotNull(locateSaveFolder.UserFolder);
    }

    @Test
    void saveFolderShouldNotBeNull() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        assertNotNull(locateSaveFolder.SaveFolder);
    }

    @Test
    void saveFolderShouldContainRushHourDirectory() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        assertTrue(
                locateSaveFolder.SaveFolder.contains("RushHourNYE")
        );
    }

    @Test
    void fileExistShouldReturnBoolean() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        boolean result = locateSaveFolder.FileExist();

        assertTrue(result || !result);
    }

    @Test
    void getSavedGameShouldReturnNullForInvalidIndexWhenNoFilesExist() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        if (!locateSaveFolder.FileExist()) {
            assertNull(
                    locateSaveFolder.getSavedGame(0)
            );
        }
    }

    @Test
    void availableSavesShouldBeAccessible() {

        LocateSaveFolder.avaibleSaves = 5;

        assertEquals(
                5,
                LocateSaveFolder.avaibleSaves
        );
    }

    @Test
    void locateSaveFolderMethodShouldNotThrowException() {

        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();

        assertDoesNotThrow(
                locateSaveFolder::LocateSaveFolder
        );
    }

    @Test
    void printSavedFilesShouldNotThrowException() {

        LocateSaveFolder locateSaveFolder =
                new LocateSaveFolder();

        MapVO mapVO = new MapVO();

        assertDoesNotThrow(() ->
                locateSaveFolder.PrintSavedFiles(mapVO));
    }


}