package hu.nye.progtech.commands;

import hu.nye.progtech.engine.JatekMezo;
import hu.nye.progtech.engine.Run;
import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Player;

import java.util.List;
import java.util.Scanner;

public class MenuCommand extends Run {


    private static boolean inGame;
    static boolean commandFound = false;
    public int invalidCommand = 0;
    static final String[] avaibleCommands = new String[]{"Start", "Load", "Exit"};

    public MenuCommand(MapVO mapVO) {
        super(mapVO);
    }

    public void printMenuCommand() {
        InGameCommand inGameCommand=new InGameCommand(getMapVO());
        LoadGame loadGame= new LoadGame();
        inGame = false;
        System.out.println("Welcome to ");
        System.out.println("\n=== MENU COMMANDS ===");
        for (int i = 0; i < avaibleCommands.length; i++) {
            System.out.println("\t\t" + avaibleCommands[i]);
        }
        while (!inGame) {
            switch (inputCommand()) {
                case "start":
                    System.out.println("\n");
                    inGame = true;
                    inGameCommand.gameCommand();
                    break;
                case "load":
                    System.out.println("\nSaved Maps:");
                    inGame = true;
                    loadGame.LoadGame(getMapVO());
                    inGameCommand.gameCommand();
                    break;
                case "exit":
                    System.out.println("Exit sikeres");
                    inGame = true;
                    System.exit(0);
                    break;
                default:
                    break;
            }

        }
    }

    protected boolean checkCommand(String command) {
        for (int i = 0; i < avaibleCommands.length; i++) {
            if (avaibleCommands[i].equalsIgnoreCase(command)) {
                commandFound = true;
            }
        }
        return commandFound;
    }

    public String inputCommand() {
        commandFound = false;
        System.out.print("Select a command: ");
        Scanner sc = new Scanner(System.in);
        String command = sc.nextLine();
        while (!checkCommand(command)) {
            invalidCommand++;
            if (invalidCommand == 3) {
                System.out.println("\nPlease use avaible command");
                for (int i = 0; i < avaibleCommands.length; i++) {
                    System.out.println("\t\t" + avaibleCommands[i]);
                }
                invalidCommand = 0;
            }
            inputCommand();
        }
        return command;
    }

    public static boolean isInGame() {
        return inGame;
    }


}
