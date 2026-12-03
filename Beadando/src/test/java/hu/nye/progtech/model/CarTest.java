package hu.nye.progtech.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    void constructorShouldCreateCar() {

        Car car = new Car(new Position(1, 2));

        assertNotNull(car);
    }

    @Test
    void getLengthShouldReturnTwo() {

        Car car = new Car(new Position(0, 0));

        assertEquals(2, car.getLength());
    }

    @Test
    void getOrientationShouldReturnHorizontal() {

        Car car = new Car(new Position(0, 0));

        assertEquals(
                Position.orientation.HORIZONTAL,
                car.getOrientation()
        );
    }

    @Test
    void getOccupiedPositionsShouldReturnTwoPositions() {

        Car car = new Car(new Position(3, 4));

        List<Position> positions = car.getOccupiedPositions();

        assertEquals(2, positions.size());
    }

    @Test
    void getOccupiedPositionsShouldReturnFirstPosition() {

        Car car = new Car(new Position(3, 4));

        List<Position> positions = car.getOccupiedPositions();

        assertEquals(3, positions.get(0).getX());
        assertEquals(4, positions.get(0).getY());
    }

    @Test
    void getOccupiedPositionsShouldReturnSecondPosition() {

        Car car = new Car(new Position(3, 4));

        List<Position> positions = car.getOccupiedPositions();

        assertEquals(4, positions.get(1).getX());
        assertEquals(4, positions.get(1).getY());
    }

    @Test
    void toStringShouldContainXCoordinate() {

        Car car = new Car(new Position(7, 2));

        assertTrue(car.toString().contains("7"));
    }

    @Test
    void toStringShouldContainYCoordinate() {

        Car car = new Car(new Position(7, 2));

        assertTrue(car.toString().contains("2"));
    }

    @Test
    void toStringShouldContainVehicleText() {

        Car car = new Car(new Position(1, 1));

        assertTrue(car.toString().contains("Jarmu"));
    }

    @Test
    void occupiedPositionsShouldBeDifferentObjects() {

        Car car = new Car(new Position(0, 0));

        List<Position> positions = car.getOccupiedPositions();

        assertNotSame(
                positions.get(0),
                positions.get(1)
        );
    }
}