import bagel.*;
import bagel.Image;
import bagel.util.Point;

public class Doors {
    private Point pos;
    private boolean open;
    private RoomType toRoom;
    private final Image lockedImg = new Image("res/locked_door.png");
    private final Image openImg = new Image("res/unlocked_door.png");
    public Doors(Point pos,RoomType toRoom) {
        this.pos = pos;
        open = false;
        this.toRoom = toRoom;
    }
    public void show() {
        if(open) openImg.draw(pos.x,pos.y);
        else lockedImg.draw(pos.x,pos.y);
    }
    public void setterOpen() {
        open = true;
    }
    public void setterClosed() {
        open = false;
    }
    public RoomType getToRoom() {
        return toRoom;
    }
}
