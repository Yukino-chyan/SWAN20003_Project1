import bagel.Input;
import bagel.Keys;
import bagel.Image;
import bagel.Font;
import bagel.util.Point;
import java.util.Optional;
import java.util.Properties;
import bagel.Window;
public class EndRoom implements Room {
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    private Doors doorToA;
    private Restart_Area restartArea;
    private Messege congratesMessege,gameoverMessege;
    boolean winFlag = false;
    public EndRoom(Doors doorToA,Point restartPos,Properties GAME_PROPS, Properties MESSAGE_PROPS) {
        this.doorToA = doorToA;
        this.restartArea = new Restart_Area(restartPos);
        this.GAME_PROPS = GAME_PROPS;
        this.MESSAGE_PROPS = MESSAGE_PROPS;
        congratesMessege = new Messege(
                MESSAGE_PROPS.getProperty("gameEnd.won"),
                new Font (GAME_PROPS.getProperty("font"),Integer.parseInt(GAME_PROPS.getProperty("title.fontSize"))),
                new Point (Window.getWidth()/2.0,Double.parseDouble(GAME_PROPS.getProperty("title.y"))), -1.0, true
        );
        gameoverMessege = new Messege(
                MESSAGE_PROPS.getProperty("gameEnd.lost"),
                new Font (GAME_PROPS.getProperty("font"),Integer.parseInt(GAME_PROPS.getProperty("title.fontSize"))),
                new Point (Window.getWidth()/2.0,Double.parseDouble(GAME_PROPS.getProperty("title.y"))), -1.0, true
        );
    }
    public RoomType id() { return RoomType.PREP; }
    public void show(Input input) {
        bg.draw(width/2,height/2);
        restartArea.show();
        doorToA.show();
        if(!winFlag) gameoverMessege.show();
        else congratesMessege.show();
    }
    public Doors getPriDoors() { return doorToA; }
    public Doors getSecDoors() { return doorToA; }
}
