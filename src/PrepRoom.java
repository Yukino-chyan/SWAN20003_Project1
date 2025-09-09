import bagel.Input;
import bagel.Keys;
import bagel.Image;
import bagel.Font;
import bagel.util.Point;
import java.util.Optional;
import java.util.Properties;
import bagel.Window;
public class PrepRoom implements Room {
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    private Doors doorToA;
    private final Image restartImg = new Image("res/restart_area.png");
    private final Point restartPos;
    private Messege title,moveMessege;
    public PrepRoom(Doors doorToA,Point restartPos,Properties GAME_PROPS, Properties MESSAGE_PROPS) {
        this.doorToA = doorToA;
        this.restartPos = restartPos;
        this.GAME_PROPS = GAME_PROPS;
        this.MESSAGE_PROPS = MESSAGE_PROPS;
        title = new Messege(
                MESSAGE_PROPS.getProperty("title"),
                new Font (GAME_PROPS.getProperty("font"),Integer.parseInt(GAME_PROPS.getProperty("title.fontSize"))),
                new Point (Window.getWidth()/2.0,Double.parseDouble(GAME_PROPS.getProperty("title.y"))), -1.0, true
        );
        moveMessege = new Messege(
                MESSAGE_PROPS.getProperty("moveMessage"),
                new Font (GAME_PROPS.getProperty("font"),Integer.parseInt(GAME_PROPS.getProperty("prompt.fontSize"))),
                new Point (Window.getWidth()/2.0,Double.parseDouble(GAME_PROPS.getProperty("moveMessage.y"))), -1.0, true
        );
    }
    public RoomType id() { return RoomType.PREP; }
    public void show(Input input) {
        bg.draw(width/2,height/2);
        restartImg.draw(restartPos.x,restartPos.y);
        doorToA.show();
        title.show();
        moveMessege.show();
    }
    public Doors getPriDoors() { return doorToA; }
    public Doors getSecDoors() { return doorToA; }
}
