package hu.nye.progtech.commands;

import hu.nye.progtech.engine.Run;
import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.GameObjects;
import hu.nye.progtech.model.ObjectList;
import hu.nye.progtech.model.Position;

import java.util.Map;
import java.util.Scanner;

public class InGameCommand  extends MenuCommand {
    public InGameCommand(MapVO mapVO) {
        super(mapVO);
    }

    public void gameCommand() {
        while(MenuCommand.isInGame()){
            System.out.println("While fut");
            break;
        }
    }
}


