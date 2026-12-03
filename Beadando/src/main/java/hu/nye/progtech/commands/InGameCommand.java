package hu.nye.progtech.commands;

import hu.nye.progtech.engine.JatekMezo;
import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.*;

import java.io.FileNotFoundException;
import java.util.*;

public class InGameCommand extends MenuCommand {
    public final JatekMezo jatekMezo = new JatekMezo();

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
        Scanner scanner = new Scanner(System.in);
        if (playersNumber == 1) {
            print(mapVO.getPlayer().getFirst().playerName + " change to: (Press enter to skip change)");
            String name = scanner.nextLine();
            if (name.length() > 0) {
                mapVO.getPlayer().getFirst().playerName = name;
            }
        }
        if (playersNumber == 2) {
            print(mapVO.getPlayer().getFirst().playerName + " change to: (Press enter to skip change)");
            String name = scanner.nextLine();
            ;
            if (name.length() > 0) {
                mapVO.getPlayer().getFirst().playerName = name;
            }
            print(mapVO.getPlayer().getLast().playerName + " change to: (Press enter to skip change)");
            name = scanner.nextLine();
            if (name.length() > 0) {
                mapVO.getPlayer().getLast().playerName = name;
            }
        }

    }

    public void changePosition() {
        print("Move: ");

        String move = new Scanner(System.in).nextLine().toLowerCase(Locale.ROOT);
        String[] moveArray = move.split(" ");
        print("" + move.length());
        while (move.length() < 3) {
            print("Move: ");
            move = new Scanner(System.in).nextLine().toLowerCase(Locale.ROOT);
        }
        moveArray = move.split(" ");
        int x = moveArray[0].charAt(0) - 'a';
        int y = Integer.parseInt(String.valueOf(moveArray[0].charAt(1))) - 1;
        int distance = Integer.parseInt(String.valueOf(moveArray[1]));

        //Ha a distance távolság a ponttól > 11 akkor túl léphet
        //print("Step: " + move + " x= " + x + " y= " + y + " distance: " + distance);

        GameObjects selectedObject = ObjectList.findObjectAt(x, y);
        print("Kiválasztott: " + selectedObject.toString());
        String selectedOrientation = String.valueOf(selectedObject.getOrientation());

        if (selectedObject != null) {
            boolean canMove = true;

            //Az orientáció alapján kövessük le a mozgást. Ha tud menni akkor állítsuk át a mátrixot, töltsük újra az objektumokat majd break, hogy kilépjünk a ciklusból.
            //Ha nem jó ahova lépni akarunk akkor kérjük újra az adatokat
            if (selectedOrientation.equalsIgnoreCase("horizontal")) {
                int leftMoveCoord = selectedObject.getOccupiedPositions().getFirst().getX();
                int rightMoveCoord = selectedObject.getOccupiedPositions().getLast().getX();

                if (distance > 0 && rightMoveCoord + distance <= 11) {

                    // Ütközésvizsgálat
                    for (int i = 1; i <= distance; i++) {

                        if (ObjectList.isOccupied(rightMoveCoord + i, y)) {
                            canMove = false;
                        }
                    }

                    if (canMove) {

                        String[][] updateMap = getMapVO().getMap();
                        int length = ObjectList.findObjectAt(x, y).getLength();

                        // Másolás jobbra
                        for (int i = 0; i < length; i++) {
                            updateMap[y][leftMoveCoord + i + distance] = updateMap[y][leftMoveCoord + i];
                        }

                        // Régi pozíció törlése
                        for (int i = 0; i < distance; i++) {
                            updateMap[y][leftMoveCoord + i] = "5";
                        }

                        getMapVO().setMap(updateMap);
                        Barrier.getBariersFromMap(getMapVO());
                    }
                }
                if (rightMoveCoord + distance > 11) {
                    print("Nem léphetsz ki a pályáról pozitív");
                }


                if (distance < 0 && leftMoveCoord + distance >= 0) {

                    // Ütközésvizsgálat
                    for (int i = 1; i <= Math.abs(distance); i++) {

                        if (ObjectList.isOccupied(leftMoveCoord - i, y)) {
                            canMove = false;
                        }
                    }

                    if (canMove) {
                        String[][] updateMap = getMapVO().getMap();
                        int length = ObjectList.findObjectAt(x, y).getLength();

                        // Másolás balra
                        for (int i = 0; i < length; i++) {
                            updateMap[y][leftMoveCoord + i + distance] = updateMap[y][leftMoveCoord + i];
                        }

                        // Régi pozíció törlése
                        for (int i = 0; i < Math.abs(distance); i++) {

                            updateMap[y][rightMoveCoord - i] = "5";
                        }

                        getMapVO().setMap(updateMap);
                        Barrier.getBariersFromMap(getMapVO());
                    }
                }
                if (leftMoveCoord + distance < 0) {
                    print("Nem léphetsz ki a pályáról negativ");
                }


            }

            if (selectedOrientation.equalsIgnoreCase("vertical")) {

                int topMoveCoord = selectedObject.getOccupiedPositions().getFirst().getY();
                int bottomMoveCoord = selectedObject.getOccupiedPositions().getLast().getY();

                if (distance > 0 && bottomMoveCoord + distance <= 11) {

                    // Ütközésvizsgálat
                    for (int i = 1; i <= distance; i++) {

                        if (ObjectList.isOccupied(x, bottomMoveCoord + i)) {
                            canMove = false;
                        }
                    }

                    if (canMove) {

                        String[][] updateMap = getMapVO().getMap();
                        int length = ObjectList.findObjectAt(x, y).getLength();

                        // Másolás lefelé
                        for (int i = 0; i < length; i++) {
                            updateMap[topMoveCoord + i + distance][x] = updateMap[topMoveCoord + i][x];
                        }

                        // Régi pozíció törlése
                        for (int i = 0; i < distance; i++) {
                            updateMap[topMoveCoord + i][x] = "5";
                        }

                        getMapVO().setMap(updateMap);
                        Barrier.getBariersFromMap(getMapVO());
                    }
                }

                if (bottomMoveCoord + distance > 11) {
                    print("Nem léphetsz ki a pályáról pozitív");
                }

                if (distance < 0 && topMoveCoord + distance >= 0) {

                    int moveDistance = -distance;

                    // Ütközésvizsgálat
                    for (int i = 1; i <= moveDistance; i++) {
                        if (ObjectList.isOccupied(x, topMoveCoord - i)) {
                            canMove = false;
                        }
                    }

                    if (canMove) {

                        String[][] updateMap = getMapVO().getMap();
                        int length = ObjectList.findObjectAt(x, y).getLength();

                        // Másolás felfelé
                        for (int i = 0; i < length; i++) {
                            updateMap[topMoveCoord + i + distance][x] = updateMap[topMoveCoord + i][x];
                        }

                        // Régi pozíció törlése
                        for (int i = 0; i < moveDistance; i++) {
                            updateMap[bottomMoveCoord - i][x] = "5";
                        }

                        getMapVO().setMap(updateMap);
                        Barrier.getBariersFromMap(getMapVO());
                    }
                }

                if (topMoveCoord + distance < 0) {
                    print("Nem léphetsz ki a pályáról negatív");
                }
            }


        }

    }

    public boolean checkWinner() {

        for (GameObjects object : new ObjectList().getObjectList()) {
            for (Position p : object.getOccupiedPositions()) {
                print("P1 kijarat: "+getPlayer().getFirst().getExitX() +"p.getx= "+p.getX());
                print("P2 kijarat: "+getPlayer().getLast().getExitX() +"p.getx= "+p.getX());
                if (getPlayer().getFirst().getExitX() == p.getX()) {
                    print("P1 kijarat: "+getPlayer().getFirst().getExitX() +"p.getx= "+p.getX());
                    print(getPlayer().getFirst().playerName + " won!");
                    return true;
                }
                if (getPlayer().getLast().getExitX() == p.getX()) {
                    print("P2 kijarat: "+getPlayer().getLast().getExitX() +"p.getx= "+p.getX());
                    print(getPlayer().getLast().playerName + " won!");
                    return true;
                }
            }
        }
        return false;
    }


    public void gameCommand() {
        Scanner scanner = new Scanner(System.in);

        ObjectList objectList = new ObjectList();
        List<GameObjects> objects = objectList.getObjectList();
        for (GameObjects g : objects) {
            System.out.println(g.getOccupiedPositions());
        }

        String playerName = getMapVO().getPlayer().get(playerId).playerName;
        //JatekMezo jatekMezo = new JatekMezo();
        boolean running = true;
        Player p1 = getMapVO().getPlayer().getFirst();
        Player p2 = getMapVO().getPlayer().getLast();
        print("Select Game Mode:\n1. Single Player\n2. Multiplayer");
        int choice = 0;
        while (true) {
            try {
                choice = scanner.nextInt();
                if (choice != 1 && choice != 2) {
                    throw new InputMismatchException("Invalid game mode! Choose 1 or 2 ");
                }
                if (choice == 1 || choice == 2) {
                    if (choice == 1) {
                        playersNumber = 1;
                        print("Do you want to change name: " + getPlayer().getFirst().playerName + " (Y/N)");
                        String answer = scanner.nextLine();
                        if (answer.equalsIgnoreCase("Y")) {
                            changeName(getMapVO());
                        }

                    }
                    if (choice == 2) {
                        playersNumber = 2;
                        print("Do you want to change names? " + getPlayer().getFirst().playerName + " vs " + getPlayer().getLast().playerName + " (Y/N)");
                        String answer = scanner.nextLine();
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
            String a = scanner.nextLine();
            switch (a.toLowerCase()) {
                case "move":
                    print("'A1 1' -to move A1 +1 to Right/Up \n\t'A1 -1' -to mobe A1 -1 to Left/Down");
                    changePosition();

                    if (playerId == 0) {
                        playerId++;
                    } else playerId--;
                    if(checkWinner()) {
                        running = false;
                        break;
                    }
                    break;
                case "exit":
                    running = false;
                    break;
                case "name":
                    changeName(getMapVO());
                    break;
                case "save":
                    System.out.print("Save name: ");
                    String Name = scanner.nextLine();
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


