package hu.nye.progtech.commands;

import hu.nye.progtech.engine.Game;
import hu.nye.progtech.engine.JatekMezo;
import hu.nye.progtech.engine.Run;
import hu.nye.progtech.map.MapVO;

import java.util.Scanner;

public class MenuCommand extends Run {

    static boolean inGame;
    static boolean commandFound = false;
    public int invalidCommand = 0;
    static final String[] avaibleCommands = new String[]{"Start", "Load", "Exit"};

    public MenuCommand(MapVO mapVO) {
        super(mapVO);
    }

    public void printMenuCommand() {
        inGame = false;
        System.out.println("\n=== MENU COMMANDS ===");
        for (int i = 0; i < avaibleCommands.length; i++) {
            System.out.println(avaibleCommands[i]);
        }
        while (!inGame) {
            switch (inputCommand()) {
                case "start":
                    System.out.println("Start sikeres");
                    inGame = true;
                    new JatekMezo().printMap(getMapVO(),getPlayer());
                    break;
                case "load":
                    System.out.println("Load sikeres");
                    inGame = true;
                    new LoadGame().LoadGame(getMapVO());
                    new JatekMezo().printMap(getMapVO(),getPlayer());
                    //Betöltés elindit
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
        System.out.println("Kiléptünk az !inGame while-ból");
    }

    protected boolean checkCommand(String command) {
        for (int i = 0; i < avaibleCommands.length; i++) {
            if (avaibleCommands[i].equalsIgnoreCase(command)) {
                System.out.println(avaibleCommands[i] + " == " + command);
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
                    System.out.println(" " + avaibleCommands[i] + " ");
                }
                invalidCommand = 0;
            }
            inputCommand();
        }
        System.out.println("inputCommand while ciklus vége");
        return command;
    }

}
