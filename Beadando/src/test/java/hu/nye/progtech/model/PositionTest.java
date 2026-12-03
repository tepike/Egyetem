package hu.nye.progtech.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void constructorShouldStoreX() {

        Position position = new Position(5, 10);

        assertEquals(5, position.getX());
    }

    @Test
    void constructorShouldStoreY() {

        Position position = new Position(5, 10);

        assertEquals(10, position.getY());
    }

    @Test
    void setXShouldChangeXCoordinate() {

        Position position = new Position(1, 2);

        position.setX(100);

        assertEquals(100, position.getX());
    }

    @Test
    void setYShouldChangeYCoordinate() {

        Position position = new Position(1, 2);

        position.setY(200);

        assertEquals(200, position.getY());
    }

    @Test
    void xCoordinateShouldBeOverwritten() {

        Position position = new Position(1, 2);

        position.setX(3);
        position.setX(8);

        assertEquals(8, position.getX());
    }

    @Test
    void yCoordinateShouldBeOverwritten() {

        Position position = new Position(1, 2);

        position.setY(5);
        position.setY(15);

        assertEquals(15, position.getY());
    }

    @Test
    void shouldAllowNegativeXCoordinate() {

        Position position = new Position(-1, 0);

        assertEquals(-1, position.getX());
    }

    @Test
    void shouldAllowNegativeYCoordinate() {

        Position position = new Position(0, -1);

        assertEquals(-1, position.getY());
    }

    @Test
    void verticalOrientationShouldExist() {

        assertEquals(
                Position.orientation.VERTICAL,
                Position.orientation.valueOf("VERTICAL")
        );
    }

    @Test
    void horizontalOrientationShouldExist() {

        assertEquals(
                Position.orientation.HORIZONTAL,
                Position.orientation.valueOf("HORIZONTAL")
        );
    }

    @Test
    void orientationShouldContainTwoValues() {

        assertEquals(
                2,
                Position.orientation.values().length
        );
    }

    @Test
    void positionObjectShouldNotBeNull() {

        Position position = new Position(1, 1);

        assertNotNull(position);
    }
}