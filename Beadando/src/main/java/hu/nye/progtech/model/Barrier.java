package hu.nye.progtech.model;

import hu.nye.progtech.map.MapVO;

import java.util.ArrayList;
import java.util.List;

public class Barrier implements GameObjects {
    private static List<Position> position = new ArrayList<Position>();
    Position pos;
    Position.orientation orientation;
    int lengt;


    public Barrier(Position position, Position.orientation orientation, int lengt) {
        this.pos = position;
        this.orientation = orientation;
        this.lengt = lengt;
    }


    @Override
    public List<Position> getOccupiedPositions() {
        List<Position> result = new ArrayList<>();

        for (int i = 0; i < lengt; i++) {

            if (orientation == Position.orientation.HORIZONTAL) {
                result.add(new Position(pos.getX() + i, pos.getY()));
            } else {
                result.add(new Position(pos.getX(), pos.getY() + i));
            }

        }

        return result;
    }


    public Position.orientation getOrientation() {
        return orientation;
    }


    public int getLength() {
        return lengt;
    }


    public static void getBariersFromMap(MapVO mapVo) {
        String[][] map = mapVo.getMap();
        position = new ArrayList<Position>();
        ObjectList.resetObjectList();


        for (int i = 0; i < mapVo.getNumberOfColumns(); i++) {
            for (int j = 0; j < mapVo.getNumberOfRows(); j++) {
                String element = map[i][j];
                if (element.equals("h")) {
                    position.add(new Position(j, i));
                }
            }
            if (!position.isEmpty()) {
                Barrier barrier = new Barrier(position.getFirst(), Position.orientation.HORIZONTAL, position.size());
                ObjectList.addObject(barrier);
                position.clear();
            }
        }
        position.clear();

        for (int i = 0; i < mapVo.getNumberOfRows(); i++) {
            for (int j = 0; j < mapVo.getNumberOfColumns(); j++) {
                String element = map[j][i];
                if (element.equals("v")) {
                    position.add(new Position(i, j));
                }
            }
            if (!position.isEmpty()) {
                Barrier barrier = new Barrier(position.getFirst(), Position.orientation.VERTICAL, position.size());
                ObjectList.addObject(barrier);
                position.clear();
            }
        }

        position.clear();

        for (int i = 0; i < mapVo.getNumberOfColumns(); i++) {
            for (int j = 0; j < mapVo.getNumberOfRows(); j++) {
                String element = map[i][j];
                if (element.equals("1")) {
                    position.add(new Position(j, i));
                }
            }
            if (!position.isEmpty()) {
                Car car = new Car(position.getFirst());
                ObjectList.addObject(car);
                position.clear();
            }
        }

        for (int i = 0; i < mapVo.getNumberOfColumns(); i++) {
            for (int j = 0; j < mapVo.getNumberOfRows(); j++) {
                String element = map[i][j];
                if (element.equals("2")) {
                    position.add(new Position(j, i));
                }
            }
            if (!position.isEmpty()) {
                Car car = new Car(position.getFirst());
                ObjectList.addObject(car);
                position.clear();
            }
        }
        //Törölj ki ha megvan az elemzés
//        System.out.println("\nKigyűjtött adatok:\n");
//        for (GameObjects object : new ObjectList().getObjectList()) {
//            System.out.println("\n"+object);
//
//            for (Position p : object.getOccupiedPositions()) {
//                System.out.println("   " + p.getX() + ", " + p.getY()+" orientation= "+object.getOrientation());
//            }
//        }
    }


    @Override
    public String toString() {
        return "Akadály Y: " + pos.getY() + " X: " + pos.getX() + " iránya: " + orientation;
    }
}
