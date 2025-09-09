import bagel.Input;
import bagel.Keys;
import bagel.Image;
import bagel.Font;
import bagel.util.Point;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import bagel.Window;
public class BattleRoom implements Room {
    private Doors priDoor,secDoor;
    private List<TreasureBox> treasureBoxes;
    private KeyBulletKin enemy;
    private final List<Wall> walls = new ArrayList<>();
    private final List<River> rivers = new ArrayList<>();
    private String id;
    BattleRoom(Doors priDoor,Doors secDoor,List<TreasureBox> treasureBoxes,KeyBulletKin enemy,List<Wall> walls,List<River> rivers) {
        this.priDoor = priDoor;
        this.secDoor = secDoor;
        this.treasureBoxes = treasureBoxes;
        this.enemy = enemy;
        this.walls.addAll(walls);
        this.rivers.addAll(rivers);
    }
    public RoomType id() {
        RoomType too = RoomType.toRoomType(this.id);
        return too;
    }
    public Doors getPriDoors() { return priDoor; }
    public Doors getSecDoors() { return secDoor; }
    public void show(Input input){
        bg.draw(width/2.0,height/2.0);
        priDoor.show();
        secDoor.show();
        enemy.show();
        for(TreasureBox t:treasureBoxes) t.show();
        for(Wall w:walls) { w.show(); }
        for(River r : rivers) { r.show(); }
    }
}
