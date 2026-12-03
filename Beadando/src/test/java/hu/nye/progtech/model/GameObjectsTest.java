package hu.nye.progtech.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameObjectsTest {

    @Test
    void containsPositionShouldReturnTrueForFirstPosition() {

        GameObjects car = new Car(new Position(1, 1));

        assertTrue(
                car.containsPosition(1, 1)
        );
    }

    @Test
    void containsPositionShouldReturnTrueForSecondPosition() {

        GameObjects car = new Car(new Position(1, 1));

        assertTrue(
                car.containsPosition(2, 1)
        );
    }

    @Test
    void containsPositionShouldReturnFalseForDifferentX() {

        GameObjects car = new Car(new Position(1, 1));

        assertFalse(
                car.containsPosition(5, 1)
        );
    }

    @Test
    void containsPositionShouldReturnFalseForDifferentY() {

        GameObjects car = new Car(new Position(1, 1));

        assertFalse(
                car.containsPosition(1, 5)
        );
    }

    @Test
    void containsPositionShouldReturnFalseForNonExistingPosition() {

        GameObjects car = new Car(new Position(1, 1));

        assertFalse(
                car.containsPosition(100, 100)
        );
    }
}