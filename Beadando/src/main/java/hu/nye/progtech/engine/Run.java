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
    private List<Player> player = new ArrayList<>();
    public Run(MapVO mapVO) {
        mapVO.setupMap();
        this.mapVO = mapVO;
        this.player=mapVO.getPlayer();
        for(Player p: player){
            System.out.println("Run voidba player: "+p.playerName);
            System.out.println("x:"+p.getExitX()+"\ny: "+p.getExitY());
        }
    }
    public void Start() throws IOException {
        LocateSaveFolder locateSaveFolder = new LocateSaveFolder();
        locateSaveFolder.LocateSaveFolder();
        //new LoadGame().LoadGame(mapVO);
/*
        for(String [] c:mapVO.getMap()){
            System.out.println(c[0]+"\t"+c[1]+"\t"+c[2]+"\t"+c[3]+"\t"+c[4]+"\t"+c[5]+"\t"+c[6]+"\t"+c[7]+"\t"+c[8]+"\t"+c[9]+"\t"+c[10]+"\t"+c[11]);
        }
        for(Player p: player){
            System.out.println("Da fak: "+p.playerName);
            System.out.println("x:"+p.getExitX()+"\ny: "+p.getExitY());
        }
*/
        //new JatekMezo().printMap(mapVO,player);
//        player.getFirst().playerName="Tupak";
//        player.getFirst().setExitX(99);
//        player.getFirst().setExitY(99);
//        player.getLast().playerName="Hessteg";
//        player.getLast().setExitX(-50);
//        player.getLast().setExitY(-50);
//        try {
//            new SaveGame().saveGame(mapVO,"Modositott");
//        } catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//        new LoadGame().LoadGame(mapVO);
//        new JatekMezo().printMap(mapVO,player);
        new MenuCommand(mapVO).printMenuCommand();


    }

    public MapVO getMapVO() {
        return mapVO;
    }

    public List<Player> getPlayer() {
        return player;
    }
}
