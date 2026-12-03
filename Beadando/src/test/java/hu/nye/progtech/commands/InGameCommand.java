package hu.nye.progtech.commands;

import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Barrier;
import hu.nye.progtech.model.Car;
import hu.nye.progtech.model.ObjectList;
import hu.nye.progtech.model.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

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
    void checkWinnerShouldReturnFalseWhenObjectListIsEmpty() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        mapVO.getPlayer().add(new Player("P1"));
        mapVO.getPlayer().add(new Player("P2"));

        InGameCommand command =
                new InGameCommand(mapVO);

        assertFalse(command.checkWinner());
    }

    @Test
    void checkWinnerShouldReturnTrueForFirstPlayer() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        Player p1 = new Player("P1");
        p1.setExitX(1);

        Player p2 = new Player("P2");
        p2.setExitX(99);

        mapVO.getPlayer().add(p1);
        mapVO.getPlayer().add(p2);

        ObjectList.addObject(
                new Car(new hu.nye.progtech.model.Position(1, 0))
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertTrue(command.checkWinner());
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
    void changeNameShouldKeepOriginalName() throws Exception {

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
                InGameCommand.class
                        .getDeclaredField("playersNumber");

        field.setAccessible(true);
        field.set(command, 1);

        command.changeName(mapVO);

        assertEquals(
                "Pisti",
                mapVO.getPlayer().getFirst().playerName
        );
    }

    @Test
    void checkWinnerShouldReturnTrueForSecondPlayer() {

        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        Player p1 = new Player("P1");
        p1.setExitX(99);

        Player p2 = new Player("P2");
        p2.setExitX(2);

        mapVO.getPlayer().add(p1);
        mapVO.getPlayer().add(p2);

        ObjectList.addObject(
                new Car(
                        new hu.nye.progtech.model.Position(2, 0)
                )
        );

        InGameCommand command =
                new InGameCommand(mapVO);

        assertTrue(command.checkWinner());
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
    void changeNameShouldUpdateTwoPlayers() throws Exception {

        System.setIn(
                new ByteArrayInputStream(
                        "Bela\nGizi\n".getBytes()
                )
        );

        MapVO mapVO = new MapVO();

        Player p1 = new Player("Player1");
        Player p2 = new Player("Player2");

        mapVO.getPlayer().add(p1);
        mapVO.getPlayer().add(p2);

        InGameCommand command =
                new InGameCommand(mapVO);

        var field =
                InGameCommand.class.getDeclaredField("playersNumber");

        field.setAccessible(true);
        field.set(command, 2);

        command.changeName(mapVO);

        assertEquals("Bela", p1.playerName);
        assertEquals("Gizi", p2.playerName);
    }
    @Test
    void changeNameShouldKeepSecondPlayerNameWhenEmptyInput() throws Exception {

        System.setIn(
                new ByteArrayInputStream(
                        "Bela\n\n".getBytes()
                )
        );

        MapVO mapVO = new MapVO();

        Player p1 = new Player("Player1");
        Player p2 = new Player("Player2");

        mapVO.getPlayer().add(p1);
        mapVO.getPlayer().add(p2);

        InGameCommand command =
                new InGameCommand(mapVO);

        var field =
                InGameCommand.class.getDeclaredField("playersNumber");

        field.setAccessible(true);
        field.set(command, 2);

        command.changeName(mapVO);

        assertEquals("Bela", p1.playerName);
        assertEquals("Player2", p2.playerName);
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
    void checkWinnerShouldReturnFalseWhenObjectPositionDoesNotMatchExit() {


        ObjectList.resetObjectList();

        MapVO mapVO = new MapVO();

        Player p1 = new Player("P1");
        p1.setExitX(10);

        Player p2 = new Player("P2");
        p2.setExitX(11);

        mapVO.getPlayer().add(p1);
        mapVO.getPlayer().add(p2);

        ObjectList.addObject(
                new Car(
                        new hu.nye.progtech.model.Position(1, 0)
                )
        );


        InGameCommand command =
                new InGameCommand(mapVO);

        assertFalse(command.checkWinner());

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




}