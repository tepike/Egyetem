package hu.nye.progtech.model;

import java.util.List;


public class Player {
    static int playerId = 1;
    public String playerName;
    private int exitX;
    private int exitY;


    public Player(String name) {
        playerName = name;
        playerId++;
    }

    public int getExitX() {
        return exitX;
    }

    public void setExitX(int exitX) {
        this.exitX = exitX;
    }

    public int getExitY() {
        return exitY;
    }

    public void setExitY(int exitY) {
        this.exitY = exitY;
    }

    public static void resetPlayer() {
        playerId = 1;
    }



}
