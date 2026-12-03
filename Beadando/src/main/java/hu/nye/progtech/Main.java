package hu.nye.progtech;



import hu.nye.progtech.engine.*;
import hu.nye.progtech.map.MapVO;

import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
    Run StartGame = new Run(new MapVO());
    StartGame.Start();







    }
}