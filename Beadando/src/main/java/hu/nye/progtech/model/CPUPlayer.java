package hu.nye.progtech.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class CPUPlayer extends Player {

    public CPUPlayer(String name) {
        super("CPU");
    }

    public static List<Integer> cpuTurn(List<GameObjects> objects) {

        Random random = new Random();
        List<Integer> result = new ArrayList<>();

        int attempts = 0;

        while (attempts < 100) {

            attempts++;

            int objectIndex = random.nextInt(objects.size());
            GameObjects selectedObject = objects.get(objectIndex);

            int objectX = selectedObject.getOccupiedPositions().getFirst().getX();
            int objectY = selectedObject.getOccupiedPositions().getFirst().getY();

            int distance = random.nextInt(5) + 1;

            if (random.nextBoolean()) {
                distance *= -1;
            }

            boolean canMove;

            if (selectedObject.getOrientation() == Position.orientation.VERTICAL) {
                canMove = canMoveVertical(selectedObject, distance);
            } else {
                canMove = canMoveHorizontal(selectedObject, distance);
            }

            if (canMove) {

                System.out.println(
                        "CPU választott: " + selectedObject +
                                " Távolság: " + distance
                );

                result.add(objectX);
                result.add(objectY);
                result.add(distance);

                return result;
            }
        }

        System.out.println("CPU nem talált lépést.");

        return result;
    }
    private static boolean canMoveVertical(GameObjects object, int distance) {

        int x = object.getOccupiedPositions().getFirst().getX();

        int head = object.getOccupiedPositions().getFirst().getY();
        int tail = object.getOccupiedPositions().getLast().getY();

        if (distance > 0) {

            for (int i = 1; i <= distance; i++) {

                if (tail + i > 5) {
                    return false;
                }

                if (ObjectList.findObjectAt(x, tail + i) != null) {
                    return false;
                }
            }

        } else {

            for (int i = 1; i <= -distance; i++) {

                if (head - i < 0) {
                    return false;
                }

                if (ObjectList.findObjectAt(x, head - i) != null) {
                    return false;
                }
            }
        }

        return true;
    }

    private static boolean canMoveHorizontal(GameObjects object, int distance) {

        int y = object.getOccupiedPositions().getFirst().getY();

        int head = object.getOccupiedPositions().getFirst().getX();
        int tail = object.getOccupiedPositions().getLast().getX();

        if (distance > 0) {

            for (int i = 1; i <= distance; i++) {

                if (tail + i > 11) {
                    return false;
                }

                if (ObjectList.findObjectAt(tail + i, y) != null) {
                    return false;
                }
            }

        } else {

            for (int i = 1; i <= -distance; i++) {

                if (head - i < 0) {
                    return false;
                }

                if (ObjectList.findObjectAt(head - i, y) != null) {
                    return false;
                }
            }
        }

        return true;
    }



}
