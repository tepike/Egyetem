package hu.nye.progtech.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObjectListTest {

    @BeforeEach
    void setUp() {
        ObjectList.resetObjectList();
    }

    @Test
    void addObjectShouldIncreaseListSize() {

        Car car = new Car(new Position(1, 1));

        ObjectList.addObject(car);

        assertEquals(
                1,
                new ObjectList().getObjectList().size()
        );
    }

    @Test
    void resetObjectListShouldClearList() {

        ObjectList.addObject(
                new Car(new Position(1, 1))
        );

        ObjectList.resetObjectList();

        assertTrue(
                new ObjectList().getObjectList().isEmpty()
        );
    }

    @Test
    void getObjectListShouldNotBeNull() {

        assertNotNull(
                new ObjectList().getObjectList()
        );
    }

    @Test
    void findObjectAtShouldReturnObject() {

        Car car = new Car(new Position(2, 3));

        ObjectList.addObject(car);

        GameObjects result =
                ObjectList.findObjectAt(2, 3);

        assertNotNull(result);
        assertSame(car, result);
    }

    @Test
    void findObjectAtShouldReturnNullWhenObjectDoesNotExist() {

        Car car = new Car(new Position(2, 3));

        ObjectList.addObject(car);

        GameObjects result =
                ObjectList.findObjectAt(10, 10);

        assertNull(result);
    }

    @Test
    void findObjectAtShouldFindSecondOccupiedPositionOfCar() {

        Car car = new Car(new Position(4, 2));

        ObjectList.addObject(car);

        GameObjects result =
                ObjectList.findObjectAt(5, 2);

        assertNotNull(result);
    }

    @Test
    void isOccupiedShouldReturnTrueForOccupiedPosition() {

        Car car = new Car(new Position(1, 1));

        ObjectList.addObject(car);

        assertTrue(
                ObjectList.isOccupied(1, 1)
        );
    }

    @Test
    void isOccupiedShouldReturnTrueForSecondCarPosition() {

        Car car = new Car(new Position(1, 1));

        ObjectList.addObject(car);

        assertTrue(
                ObjectList.isOccupied(2, 1)
        );
    }

    @Test
    void isOccupiedShouldReturnFalseForFreePosition() {

        Car car = new Car(new Position(1, 1));

        ObjectList.addObject(car);

        assertFalse(
                ObjectList.isOccupied(10, 10)
        );
    }

    @Test
    void setObjectPositionShouldExecuteWithoutException() {

        Car car = new Car(new Position(1, 1));

        ObjectList.addObject(car);

        assertDoesNotThrow(() ->
                ObjectList.setObjectPosition(
                        1,
                        1,
                        2,
                        2
                )
        );
    }
}