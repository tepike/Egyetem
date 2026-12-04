package hu.nye.progtech.engine;

import hu.nye.progtech.commands.LoadGame;
import hu.nye.progtech.commands.MenuCommand;
import hu.nye.progtech.map.MapVO;
import hu.nye.progtech.model.Player;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Run {
    private final MapVO mapVO;
    public boolean inGame;
    private List<Player> player = new ArrayList<>();
    public Run(MapVO mapVO) {
        mapVO.setupMap();
        this.mapVO = mapVO;
        this.player=mapVO.getPlayer();
    }
    public void Start() throws IOException {
        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();
        locateSaveFolder.LocateSaveFolder();
        new MenuCommand(mapVO).printMenuCommand();


    }

    public MapVO getMapVO() {
        return mapVO;
    }

    public List<Player> getPlayer() {
        return player;
    }

}
