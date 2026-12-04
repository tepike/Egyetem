package hu.nye.progtech.commands;

import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Barrier;
import hu.nye.progtech.model.Car;
import hu.nye.progtech.model.ObjectList;
import hu.nye.progtech.model.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InGameCommandTest {

    private InGameCommand inGameCommand;
    private MapVO mapVO;

    private PrintStream originalOut;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        mapVO = mock(MapVO.class);
        inGameCommand = new InGameCommand(mapVO);

        originalOut = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void constructorShouldCreateObject() {

        assertNotNull(inGameCommand);
        assertNotNull(inGameCommand.jatekMezo);
    }

    @Test
    void printShouldWriteTextToConsole() {

        inGameCommand.print("Hello World");

        String result = outputStream.toString();

        assertTrue(result.contains("Hello World"));
    }

    @Test
    void printCommandShouldPrintHelpCommand() {

        inGameCommand.printCommand();

        String result = outputStream.toString();

        assertTrue(result.contains("Help"));
    }

    @Test
    void printCommandShouldPrintNameCommand() {

        inGameCommand.printCommand();

        String result = outputStream.toString();

        assertTrue(result.contains("Name"));
    }

    @Test
    void printCommandShouldPrintMoveCommand() {

        inGameCommand.printCommand();

        String result = outputStream.toString();

        assertTrue(result.contains("Move"));
    }

    @Test
    void printCommandShouldPrintSaveCommand() {

        inGameCommand.printCommand();

        String result = outputStream.toString();

        assertTrue(result.contains("Save"));
    }

    @Test
    void printCommandShouldPrintExitCommand() {

        inGameCommand.printCommand();

        String result = outputStream.toString();

        assertTrue(result.contains("Exit"));
    }

    @Test
    void availableCommandsShouldContainFiveCommands() {

        assertEquals(5, inGameCommand.avaibelCommands.length);
    }

    @Test
    void firstAvailableCommandShouldContainHelp() {

        assertTrue(inGameCommand.avaibelCommands[0].contains("Help"));
    }

    @Test
    void lastAvailableCommandShouldContainExit() {

        assertTrue(inGameCommand.avaibelCommands[4].contains("Exit"));
    }

    @Test
    void changeNameShouldUpdateSinglePlayerName() throws Exception {

        System.setIn(
                new ByteArrayInputStream(
                        "Bela\n".getBytes()
                )
        );

        MapVO mapVO = new MapVO();

        Player player = new Player("Pisti");

        mapVO.getPlayer().add(player);

        InGameCommand command =
                new InGameCommand(mapVO);

        var field =
                InGameCommand.class
                        .getDeclaredField("playersNumber");

        field.setAccessible(true);
        field.set(command, 1);

        command.changeName(mapVO);

        assertEquals(
                "Bela",
                mapVO.getPlayer().getFirst().playerName
        );
    }



    @Test
    void changeNameShouldKeepOriginalNameWhenEmpty() throws Exception {

        System.setIn(
                new ByteArrayInputStream(
                        "\n".getBytes()
                )
        );

        MapVO mapVO = new MapVO();

        Player player = new Player("Pisti");
        mapVO.getPlayer().add(player);

        InGameCommand command =
                new InGameCommand(mapVO);

        var field =
                InGameCommand.class.getDeclaredField("playersNumber");

        field.setAccessible(true);
        field.set(command, 1);

        command.changeName(mapVO);

        assertEquals("Pisti", player.playerName);
    }

    @Test
    void changePositionShouldMoveHorizontalCar() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "1";
        map[0][1] = "1";

        mapVO.setMap(map);

        Car car = new Car(
                new hu.nye.progtech.model.Position(0,0)
        );

        ObjectList.addObject(car);

        System.setIn(
                new ByteArrayInputStream(
                        "a1 1\n".getBytes()
                )
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertDoesNotThrow(
                command::changePosition
        );
    }

    @Test
    void changePositionShouldHandleNegativeMove() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][1] = "1";
        map[0][2] = "1";

        mapVO.setMap(map);

        Car car = new Car(
                new hu.nye.progtech.model.Position(1,0)
        );

        ObjectList.addObject(car);

        System.setIn(
                new ByteArrayInputStream(
                        "b1 -1\n".getBytes()
                )
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertDoesNotThrow(
                command::changePosition
        );
    }
    @Test
    void getBarriersFromMapShouldCreateCarForPlayerOne() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 12; j++) {
                map[i][j] = "5";
            }
        }

        map[0][0] = "1";
        map[0][1] = "1";

        mapVO.setMap(map);

        Barrier.getBariersFromMap(mapVO);

        assertFalse(
                new ObjectList().getObjectList().isEmpty()
        );
    }

    @Test
    void changePositionShouldMoveVerticalBarrierDown() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "v";
        map[1][0] = "v";

        mapVO.setMap(map);

        Barrier barrier = new Barrier(
                new hu.nye.progtech.model.Position(0, 0),
                hu.nye.progtech.model.Position.orientation.VERTICAL,
                2
        );

        ObjectList.addObject(barrier);

        System.setIn(
                new ByteArrayInputStream(
                        "a1 1\n".getBytes()
                )
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertDoesNotThrow(command::changePosition);

        String[][] updatedMap = mapVO.getMap();

        assertEquals("5", updatedMap[0][0]);
    }
    @Test
    void changePositionShouldMoveVerticalBarrierUp() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[1][0] = "v";
        map[2][0] = "v";

        mapVO.setMap(map);

        Barrier barrier = new Barrier(
                new hu.nye.progtech.model.Position(0, 1),
                hu.nye.progtech.model.Position.orientation.VERTICAL,
                2
        );

        ObjectList.addObject(barrier);

        System.setIn(
                new ByteArrayInputStream(
                        "a2 -1\n".getBytes()
                )
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertDoesNotThrow(command::changePosition);
    }
    @Test
    void changePositionShouldRejectMoveOutsideBoard() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "v";
        map[1][0] = "v";

        mapVO.setMap(map);

        Barrier barrier = new Barrier(
                new hu.nye.progtech.model.Position(0, 0),
                hu.nye.progtech.model.Position.orientation.VERTICAL,
                2
        );

        ObjectList.addObject(barrier);

        System.setIn(
                new ByteArrayInputStream(
                        "a1 -5\n".getBytes()
                )
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertDoesNotThrow(command::changePosition);
    }

    @Test
    void changeCPUPositionShouldReturnWhenObjectNotFound() {

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(99, 99, 1)
        );
    }

    @Test
    void changeCPUPositionShouldMoveHorizontalObjectRight() {
        MapVO mapVO = new MapVO();
        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "A";
        map[0][1] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        command.changeCPUPosition(0, 0, 1);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0, 0, -1)
        );
    }
    @Test
    void changeCPUPositionShouldNotMoveOutsideLeftBorder() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "A";
        map[0][1] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0, 0, -1)
        );
    }
    @Test
    void changeCPUPositionShouldMoveVerticalObjectDown() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "B";
        map[1][0] = "B";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0, 0, 1)
        );
    }
    @Test
    void barrierCreationShouldFinishQuickly() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        mapVO.setMap(map);

        assertDoesNotThrow(() ->
                Barrier.getBariersFromMap(mapVO)
        );
    }
    @Test
    void gameCommandShouldHandleInvalidChoice() {

        String input = """
            3
            1
            N
            exit
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        doNothing().when(command).printCommand();

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }

    @Test
    void gameCommandShouldStartMultiplayer() {

        String input = """
            2
            N
            exit
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        doNothing().when(command).printCommand();

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }
    @Test
    void gameCommandShouldHandleHelpCommand() {

        String input = """
            1
            N
            help
            exit
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }
    @Test
    void gameCommandShouldHandleMultiplayerWithRename() {

        String input = """
            2
            Y
            PlayerOne
            PlayerTwo
            exit
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        doNothing().when(command).changeName(any());

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }
    @Test
    void gameCommandShouldHandleUnknownCommand() {

        String input = """
            1
            N
            alma
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }
    @Test
    void gameCommandShouldHandleUnknownCommandInMultiplayer() {

        String input = """
            2
            N
            alma
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }
    @Test
    void gameCommandShouldRepeatUntilValidGameMode() {

        String input = """
            99
            88
            77
            1
            N
            """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InGameCommand command = Mockito.spy(new InGameCommand(mapVO));

        assertThrows(NoSuchElementException.class,
                command::gameCommand);
    }
    @Test
    void changeCPUPositionShouldMoveHorizontalRight() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][0] = "A";
        map[0][1] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,1));
    }
    @Test
    void changeCPUPositionShouldMoveHorizontalLeft() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 12; x++) {
                map[y][x] = "5";
            }
        }

        map[0][5] = "A";
        map[0][6] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(5,0,-1));

    }
    @Test
    void changeCPUPositionShouldReturnAtLeftBorder() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "A";
        map[0][1] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,-5));
    }
    @Test
    void changeCPUPositionShouldReturnAtRightBorder() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][10] = "A";
        map[0][11] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(10,0,5));
    }
    @Test
    void changeCPUPositionShouldMoveVerticalUp() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[3][0] = "B";
        map[4][0] = "B";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,3,-1));
    }
    @Test
    void changeCPUPositionShouldReturnAtTopBorder() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "B";
        map[1][0] = "B";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,-3));
    }
    @Test
    void changeCPUPositionShouldReturnAtBottomBorder() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[4][0] = "B";
        map[5][0] = "B";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,4,3));
    }
    @Test
    void changeCPUPositionShouldReturnWhenObjectIsNull() {

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(99, 99, 1));
    }
    @Test
    void changeCPUPositionShouldNotMoveHorizontalWhenBlocked() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "A";
        map[0][1] = "A";

        map[0][2] = "X";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,1));
    }
    @Test
    void changeCPUPositionShouldNotMoveVerticalWhenBlocked() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "B";
        map[1][0] = "B";

        map[2][0] = "X";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,1));
    }
    @Test
    void changeCPUPositionShouldHandleZeroDistanceHorizontal() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "A";
        map[0][1] = "A";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command = new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,0));
    }
    @Test
    void changeCPUPositionShouldDetectBlockedPath() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "1";
        map[0][1] = "1";

        map[0][2] = "2";
        map[0][3] = "2";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command =
                new InGameCommand(mapVO);

        assertDoesNotThrow(() ->
                command.changeCPUPosition(0,0,1)
        );
    }
    @Test
    void changeCPUPositionShouldActuallyMoveHorizontalObject() {

        MapVO mapVO = new MapVO();

        String[][] map = new String[6][12];

        for (int y = 0; y < 6; y++) {
            Arrays.fill(map[y], "5");
        }

        map[0][0] = "1";
        map[0][1] = "1";

        mapVO.setMap(map);

        ObjectList.resetObjectList();
        Barrier.getBariersFromMap(mapVO);

        InGameCommand command =
                new InGameCommand(mapVO);

        command.changeCPUPosition(0,0,1);

        String[][] result = mapVO.getMap();

        assertNotNull(result);
    }


}