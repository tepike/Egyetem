package hu.nye.progtech.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BarrierTest {

    @Test
    void constructorShouldCreateHorizontalBarrier() {

        Position position = new Position(2, 3);

        Barrier barrier = new Barrier(
                position,
                Position.orientation.HORIZONTAL,
                3
        );

        assertNotNull(barrier);
    }

    @Test
    void getOrientationShouldReturnHorizontal() {

        Barrier barrier = new Barrier(
                new Position(0, 0),
                Position.orientation.HORIZONTAL,
                2
        );

        assertEquals(
                Position.orientation.HORIZONTAL,
                barrier.getOrientation()
        );
    }

    @Test
    void getOrientationShouldReturnVertical() {

        Barrier barrier = new Barrier(
                new Position(0, 0),
                Position.orientation.VERTICAL,
                2
        );

        assertEquals(
                Position.orientation.VERTICAL,
                barrier.getOrientation()
        );
    }

    @Test
    void getLengthShouldReturnLength() {

        Barrier barrier = new Barrier(
                new Position(0, 0),
                Position.orientation.HORIZONTAL,
                5
        );

        assertEquals(5, barrier.getLength());
    }

    @Test
    void getOccupiedPositionsShouldReturnCorrectSizeForHorizontalBarrier() {

        Barrier barrier = new Barrier(
                new Position(1, 1),
                Position.orientation.HORIZONTAL,
                4
        );

        List<Position> positions = barrier.getOccupiedPositions();

        assertEquals(4, positions.size());
    }

    @Test
    void getOccupiedPositionsShouldGenerateHorizontalPositions() {

        Barrier barrier = new Barrier(
                new Position(1, 1),
                Position.orientation.HORIZONTAL,
                3
        );

        List<Position> positions = barrier.getOccupiedPositions();

        assertEquals(1, positions.get(0).getX());
        assertEquals(2, positions.get(1).getX());
        assertEquals(3, positions.get(2).getX());

        assertEquals(1, positions.get(0).getY());
        assertEquals(1, positions.get(1).getY());
        assertEquals(1, positions.get(2).getY());
    }

    @Test
    void getOccupiedPositionsShouldReturnCorrectSizeForVerticalBarrier() {

        Barrier barrier = new Barrier(
                new Position(2, 2),
                Position.orientation.VERTICAL,
                4
        );

        List<Position> positions = barrier.getOccupiedPositions();

        assertEquals(4, positions.size());
    }

    @Test
    void getOccupiedPositionsShouldGenerateVerticalPositions() {

        Barrier barrier = new Barrier(
                new Position(5, 1),
                Position.orientation.VERTICAL,
                3
        );

        List<Position> positions = barrier.getOccupiedPositions();

        assertEquals(5, positions.get(0).getX());
        assertEquals(5, positions.get(1).getX());
        assertEquals(5, positions.get(2).getX());

        assertEquals(1, positions.get(0).getY());
        assertEquals(2, positions.get(1).getY());
        assertEquals(3, positions.get(2).getY());
    }

    @Test
    void toStringShouldContainCoordinates() {

        Barrier barrier = new Barrier(
                new Position(4, 2),
                Position.orientation.HORIZONTAL,
                2
        );

        String result = barrier.toString();

        assertTrue(result.contains("4"));
        assertTrue(result.contains("2"));
    }

    @Test
    void toStringShouldContainOrientation() {

        Barrier barrier = new Barrier(
                new Position(0, 0),
                Position.orientation.VERTICAL,
                2
        );

        String result = barrier.toString();

        assertTrue(result.contains("VERTICAL"));
    }
}