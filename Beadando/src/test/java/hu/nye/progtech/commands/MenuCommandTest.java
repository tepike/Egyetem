package hu.nye.progtech.commands;

import hu.nye.progtech.map.MapVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuCommandTest {

    private MenuCommand menuCommand;
    private MapVO mapVO;

    @BeforeEach
    void setUp() {
        mapVO = mock(MapVO.class);
        menuCommand = new MenuCommand(mapVO);

        // statikus állapot nullázása
        MenuCommand.commandFound = false;
    }

    @Test
    void checkCommandShouldReturnTrueForStart() {
        assertTrue(menuCommand.checkCommand("Start"));
    }

    @Test
    void checkCommandShouldReturnTrueForStartLowerCase() {
        assertTrue(menuCommand.checkCommand("start"));
    }

    @Test
    void checkCommandShouldReturnTrueForLoad() {
        assertTrue(menuCommand.checkCommand("Load"));
    }

    @Test
    void checkCommandShouldReturnTrueForExit() {
        assertTrue(menuCommand.checkCommand("Exit"));
    }

    @Test
    void checkCommandShouldIgnoreCase() {
        assertTrue(menuCommand.checkCommand("eXiT"));
    }

    @Test
    void checkCommandShouldReturnFalseForInvalidCommand() {
        assertFalse(menuCommand.checkCommand("invalid"));
    }

    @Test
    void checkCommandShouldReturnFalseForEmptyString() {
        assertFalse(menuCommand.checkCommand(""));
    }

    @Test
    void checkCommandShouldReturnFalseForWhitespace() {
        assertFalse(menuCommand.checkCommand(" "));
    }

    @Test
    void isInGameShouldBeFalseInitially() {
        assertFalse(MenuCommand.isInGame());
    }

    @Test
    void shouldReturnStartCommand() {

        String input = "start\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        MenuCommand menuCommand = new MenuCommand(mapVO);

        String result = menuCommand.inputCommand();

        assertEquals("start", result);
    }
    @Test
    void shouldAskAgainAfterInvalidCommand() {

        String input = "alma\nstart\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        MenuCommand menuCommand = new MenuCommand(mapVO);

        String result = menuCommand.inputCommand();

        assertEquals("start", result);
    }

    @Test
    void shouldResetInvalidCounterAfterThreeInvalidCommands() {

        String input = """
            alma
            körte
            szilva
            start
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        MenuCommand menuCommand = new MenuCommand(mapVO);

        String result = menuCommand.inputCommand();

        assertEquals("start", result);
    }

}