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

    static boolean playerTurn = true;
    static int playerId = 0;
    public String[] avaibelCommands = {"'Help' -to show commands", "'Name' -to change player name", "'Move -to change position", "'Save' -then give name", "'Exit' -to close the game\n"};
    private int playersNumber = 0;
    private final Scanner sc = new Scanner(System.in);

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
            ;
            if (name.length() > 0) {
                mapVO.getPlayer().getFirst().playerName = name;
            }
            print(mapVO.getPlayer().getLast().playerName + " change to: (Press enter to skip change)");
            String name2 = new Scanner(System.in).nextLine();
            if (name.length() > 0) {
                mapVO.getPlayer().getLast().playerName = name2;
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
            move = sc.nextLine().toLowerCase(Locale.ROOT);
        }
        moveArray = move.split(" ");
        int x = moveArray[0].charAt(0) - 'a';
        int y = Integer.parseInt(String.valueOf(moveArray[0].charAt(1))) - 1;
        int distance = Integer.parseInt(String.valueOf(moveArray[1]));
        while (ObjectList.findObjectAt(x, y) == null) {
            print("There is no object at " + x + ", " + y);
            print("Move: ");
            move = sc.nextLine().toLowerCase(Locale.ROOT);
            while (move.length() < 3) {
                print("Move: ");
                move = sc.nextLine().toLowerCase(Locale.ROOT);
            }
            moveArray = move.split(" ");
            x = moveArray[0].charAt(0) - 'a';
            y = Integer.parseInt(String.valueOf(moveArray[0].charAt(1))) - 1;
            distance = Integer.parseInt(String.valueOf(moveArray[1]));
        }

        GameObjects selectedObject = ObjectList.findObjectAt(x, y);
        String selectedOrientation = String.valueOf(selectedObject.getOrientation());


        if (selectedObject != null) {
            boolean canMove = true;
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
    public void changeCPUPosition(int x, int y, int distance) {

        GameObjects selectedObject = ObjectList.findObjectAt(x, y);

        if (selectedObject == null) {
            print("Nincs objektum a megadott helyen.");
            return;
        }

        boolean canMove = true;

        if (selectedObject.getOrientation() == Position.orientation.HORIZONTAL) {

            int leftMoveCoord =
                    selectedObject.getOccupiedPositions().getFirst().getX();

            int rightMoveCoord =
                    selectedObject.getOccupiedPositions().getLast().getX();

            if (distance > 0) {

                if (rightMoveCoord + distance > 11) {
                    return;
                }

                for (int i = 1; i <= distance; i++) {

                    if (ObjectList.isOccupied(rightMoveCoord + i, y)) {
                        canMove = false;
                    }
                }

                if (canMove) {

                    String[][] updateMap = getMapVO().getMap();
                    int length = selectedObject.getLength();

                    for (int i = 0; i < length; i++) {
                        updateMap[y][leftMoveCoord + i + distance] =
                                updateMap[y][leftMoveCoord + i];
                    }

                    for (int i = 0; i < distance; i++) {
                        updateMap[y][leftMoveCoord + i] = "5";
                    }

                    getMapVO().setMap(updateMap);
                    Barrier.getBariersFromMap(getMapVO());
                }

            } else {

                int moveDistance = -distance;

                if (leftMoveCoord - moveDistance < 0) {
                    return;
                }

                for (int i = 1; i <= moveDistance; i++) {

                    if (ObjectList.isOccupied(leftMoveCoord - i, y)) {
                        canMove = false;
                    }
                }

                if (canMove) {

                    String[][] updateMap = getMapVO().getMap();
                    int length = selectedObject.getLength();

                    for (int i = 0; i < length; i++) {
                        updateMap[y][leftMoveCoord + i + distance] =
                                updateMap[y][leftMoveCoord + i];
                    }

                    for (int i = 0; i < moveDistance; i++) {
                        updateMap[y][rightMoveCoord - i] = "5";
                    }

                    getMapVO().setMap(updateMap);
                    Barrier.getBariersFromMap(getMapVO());
                }
            }

        } else {

            int topMoveCoord =
                    selectedObject.getOccupiedPositions().getFirst().getY();

            int bottomMoveCoord =
                    selectedObject.getOccupiedPositions().getLast().getY();

            if (distance > 0) {

                if (bottomMoveCoord + distance > 5) {
                    return;
                }

                for (int i = 1; i <= distance; i++) {

                    if (ObjectList.isOccupied(x, bottomMoveCoord + i)) {
                        canMove = false;
                    }
                }

                if (canMove) {

                    String[][] updateMap = getMapVO().getMap();
                    int length = selectedObject.getLength();

                    for (int i = 0; i < length; i++) {
                        updateMap[topMoveCoord + i + distance][x] =
                                updateMap[topMoveCoord + i][x];
                    }

                    for (int i = 0; i < distance; i++) {
                        updateMap[topMoveCoord + i][x] = "5";
                    }

                    getMapVO().setMap(updateMap);
                    Barrier.getBariersFromMap(getMapVO());
                }

            } else {

                int moveDistance = -distance;

                if (topMoveCoord - moveDistance < 0) {
                    return;
                }

                for (int i = 1; i <= moveDistance; i++) {

                    if (ObjectList.isOccupied(x, topMoveCoord - i)) {
                        canMove = false;
                    }
                }

                if (canMove) {

                    String[][] updateMap = getMapVO().getMap();
                    int length = selectedObject.getLength();

                    for (int i = 0; i < length; i++) {
                        updateMap[topMoveCoord + i + distance][x] =
                                updateMap[topMoveCoord + i][x];
                    }

                    for (int i = 0; i < moveDistance; i++) {
                        updateMap[bottomMoveCoord - i][x] = "5";
                    }

                    getMapVO().setMap(updateMap);
                    Barrier.getBariersFromMap(getMapVO());
                }
            }
        }
    }
//
//    public boolean checkWinner() {
//        List<Player> player = getMapVO().getPlayer();
//        List<GameObjects> objects = new ObjectList().getObjectList();
//        int Player1 = objects.get(objects.size() - 2).getOccupiedPositions().getFirst().getX() + 1;
//        int Player2 = objects.get(objects.size() - 1).getOccupiedPositions().getFirst().getX();
//        if (Player1 == player.getFirst().getExitX()) {
//            print(player.getFirst().playerName + " Nyert!");
//            return true;
//        }
//        if (Player2 == player.getLast().getExitX()) {
//            print(player.getLast().playerName + " Nyert!");
//            return true;
//        }
//
//
//        return false;
//    }


    public void gameCommand() {
        List<Player> playerList = getMapVO().getPlayer();
        ObjectList objectList = new ObjectList();
        List<GameObjects> objects = objectList.getObjectList();
        for (GameObjects g : objects) {
            System.out.println(g.getOccupiedPositions());
        }
        boolean running = false;
        print("Select Game Mode:\n1. Single Player\n2. Multiplayer");
        int choice = 0;
        while (true) {
            try {
                choice = sc.nextInt();
                while (choice != 1 && choice != 2) {
                    print("Please enter a number between 1 and 2");
                    choice = sc.nextInt();
                }
                if (choice == 1) {
                    playersNumber = 1;
                    print("Do you want to change name: " + playerList.getFirst().playerName + " (Y/N)");
                    String answer = new Scanner(System.in).nextLine();
                    if (answer.equalsIgnoreCase("Y")) {
                        changeName(getMapVO());
                    }
                    running = true;

                }
                if (choice == 2) {
                    playersNumber = 2;
                    playerList.getLast().playerName="Player2";
                    print("Do you want to change names? " + playerList.getFirst().playerName + " vs " + playerList.getLast().playerName + " (Y/N)");
                    String answer = new Scanner(System.in).nextLine();
                    if (answer.equalsIgnoreCase("Y")) {
                        changeName(getMapVO());
                    }
                    running = true;

                }
                break;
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
            if (playersNumber == 1) {

                while (!playerTurn) {
                    print("Ai lép!");
                    List<Integer> list = CPUPlayer.cpuTurn(ObjectList.getObjectList());
                    changeCPUPosition(list.getFirst(),list.get(1),list.getLast());
                    jatekMezo.printMap(getMapVO(), getPlayer());
                    playerTurn = !playerTurn;
                    break;
                }
            }
            System.out.print(getMapVO().getPlayer().get(playerId).playerName + " " + " Choose: ");
            String a = new Scanner(System.in).nextLine().toLowerCase(Locale.ROOT);
            switch (a) {
                case "move":
                    print("\t'A1 1' -to move A1 +1 to Right/Up \n\t'A1 -1' -to mobe A1 -1 to Left/Down");
                    if (playersNumber == 1) {
                        if (playerId == 0) {
                            changePosition();
                            playerTurn = !playerTurn;
                        } else {
                            playerTurn = !playerTurn;
                        }


                    } else {
                        if (playerId == 0) {
                            changePosition();
                            playerId++;
                        } else {
                            changePosition();
                            playerId--;
                        }
                    }
                    //checkWinner();
                    break;
                case "exit":
                    running = false;
                    break;
                case "name":
                    changeName(getMapVO());
                    break;
                case "save":
                    System.out.print("Save name: ");
                    String Name = sc.nextLine();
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
    }
}


