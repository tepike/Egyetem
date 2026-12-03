package hu.nye.progtech.engine;

import hu.nye.progtech.map.MapVO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class GenerateMapTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void shouldCreateGenerateMap() {
        GenerateMap generateMap = new GenerateMap();

        assertNotNull(generateMap);
    }

    @Test
    void startGenerationShouldPrintDefaultMessage() {

        GenerateMap generateMap = new GenerateMap();

        generateMap.StartGeneration();

        assertTrue(
                outputStream.toString()
                        .contains("Generating empty named map like default Map")
        );
    }

    @Test
    void startGenerationWithNameShouldPrintCustomMessage() {

        GenerateMap generateMap = new GenerateMap();

        generateMap.StartGeneration("test");

        assertTrue(
                outputStream.toString()
                        .contains("Generating costume map")
        );
    }

    @Test
    void startGenerationWithNameShouldSetMapName() {

        GenerateMap generateMap = new GenerateMap();

        generateMap.StartGeneration("testMap");

        assertEquals("testMap", MapVO.mapName);
    }

    @Test
    void startGenerationShouldNotChangeMapName() {

        MapVO.mapName = "default";

        GenerateMap generateMap = new GenerateMap();

        generateMap.StartGeneration();

        assertEquals("default", MapVO.mapName);
    }
}