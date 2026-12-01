package hu.nye.progtech.commands;

import hu.nye.progtech.engine.JatekMezo;
import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.*;

import java.io.FileNotFoundException;
import java.util.*;

public class InGameCommand extends MenuCommand {
    public InGameCommand(MapVO mapVO) {
        super(mapVO);
    }

    static int playerId = 0;
    public String[] avaibelCommands = {"'Help' -to show commands", "'Name' -to change player name", "'Move -to change position", "'Save' -then give name", "'Exit' -to close the game\n"};
    private int playersNumber = 0;

    public void print(String data) {
        System.out.println(data);
    }

    public void printCommand() {
        for (String command : avaibelCommands) {
            System.out.println("\t" + command);
        }
    }

    public void changeName(MapVO mapVO) {
        if (playersNumber == 1) {
            print(mapVO.getPlayer().getFirst().playerName + " change to: (Press enter to skip change)");
            String name = new Scanner(System.in).nextLine();
            if (name.length() > 0) {
                mapVO.getPlayer().getFirst().playerName = name;
            }
        }
        if (playersNumber == 2) {
            print(mapVO.getPlayer().getFirst().playerName + " change to: (Press enter to skip change)");
            String name = new Scanner(System.in).nextLine();
            if (name.length() > 0) {
                mapVO.getPlayer().getFirst().playerName = name;
            }
            print(mapVO.getPlayer().getLast().playerName + " change to: (Press enter to skip change)");
            name = new Scanner(System.in).nextLine();
            if (name.length() > 0) {
                mapVO.getPlayer().getLast().playerName = name;
            }
        }

    }

    public void changePosition() {
        print("Move: ");
        String move = new Scanner(System.in).nextLine().toLowerCase(Locale.ROOT);
        String[] moveArray = move.split(" ");
        int x = moveArray[0].charAt(0) - 'a';
        int y = Integer.parseInt(String.valueOf(moveArray[0].charAt(1))) - 1;
        int distance = Integer.parseInt(String.valueOf(moveArray[1]));
        //Ha a distance távolság a ponttól > 11 akkor túl léphet
        print("Step: " + move + " x= " + x + " y= " + y + " distance: " + distance);
        GameObjects selectedObject = ObjectList.findObjectAt(x, y);


        if (selectedObject != null) {
            System.out.println("Irány: "+selectedObject.getOrientation()+" Méret: "+selectedObject.getLength());
            print("Kezdo ertek x-re nézve: "+selectedObject.getOccupiedPositions().getFirst().getX()+" Vegzo ertek x-re nézve: "+selectedObject.getOccupiedPositions().getLast().getX());
        }


    }


    public void gameCommand() {


        ObjectList objectList = new ObjectList();
        List<GameObjects> objects = objectList.getObjectList();
        for (GameObjects g : objects) {
            System.out.println(g.getOccupiedPositions());
        }

        String playerName = getMapVO().getPlayer().get(playerId).playerName;
        JatekMezo jatekMezo = new JatekMezo();
        boolean running = true;
        Player p1 = getMapVO().getPlayer().getFirst();
        Player p2 = getMapVO().getPlayer().getLast();
        print("Select Game Mode:\n1. Single Player\n2. Multiplayer");
        int choice = 0;
        while (true) {
            try {
                choice = new Scanner(System.in).nextInt();
                if (choice != 1 && choice != 2) {
                    throw new InputMismatchException("Invalid game mode! Choose 1 or 2 ");
                }
                if (choice == 1 || choice == 2) {
                    if (choice == 1) {
                        playersNumber = 1;
                        print("Do you want to change name: " + getPlayer().getFirst().playerName + " (Y/N)");
                        String answer = new Scanner(System.in).nextLine();
                        if (answer.equalsIgnoreCase("Y")) {
                            changeName(getMapVO());
                        }

                    }
                    if (choice == 2) {
                        playersNumber = 2;
                        print("Do you want to change names? " + getPlayer().getFirst().playerName + " vs " + getPlayer().getLast().playerName + " (Y/N)");
                        String answer = new Scanner(System.in).nextLine();
                        if (answer.equalsIgnoreCase("Y")) {
                            changeName(getMapVO());
                        }

                    }
                    break;
                }
            } catch (NumberFormatException e) {
                print(choice + " is not a number! " + "Please enter a valid NUMBER! Choose 1 or 2");
            } catch (InputMismatchException e) {
                print("Please enter a valid number! Choose 1 or 2");
            }
        }
        print("\nAvaible commands:");
        printCommand();
        while (running) {
            jatekMezo.printMap(getMapVO(), getPlayer());
            System.out.print(getMapVO().getPlayer().get(playerId).playerName + " " + " Choose: ");
            String a = new Scanner(System.in).nextLine();
            switch (a.toLowerCase()) {
                case "move":
                    print("'A1 1' -to move A1 +1 to Right/Up \n\t'A1 -1' -to mobe A1 -1 to Left/Down");
                    changePosition();

                    if (playerId == 0) {
                        playerId++;
                    } else playerId--;
                    break;
                case "exit":
                    running = false;
                    break;
                case "name":
                    changeName(getMapVO());
                    break;
                case "save":
                    System.out.print("Save name: ");
                    String Name = new Scanner(System.in).nextLine();
                    String saveName[] = Name.split(" ");
                    try {
                        new SaveGame().saveGame(getMapVO(), saveName[0]);
                    } catch (FileNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    System.exit(0);
                    break;
                case "help":
                    printCommand();
                    break;
                default:
                    print("Invalid Input! Choose a valid option!");
                    break;

            }


        }
        playersNumber = 0;
        playerId = 0;
    }
}


