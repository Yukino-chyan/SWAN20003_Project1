import bagel.*;
import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;
import java.util.Properties;

public class Player {
    private final Image playerLeft = new Image("res/player_left.png");
    private final Image playerRight = new Image("res/player_right.png");
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    private int coin,speed;
    private double health;
    private Rectangle bounds;
    private int win = 0;
    Messege messegeCoin,messegeHealth;
    Point playerPos;
    public Player (Point playerPos,int coin,int health,int speed,Properties GAME_PROPS,Properties MESSAGE_PROPS) {
        this.playerPos = playerPos;
        this.coin = coin;
        this.health = health;
        this.speed = speed;
        this.GAME_PROPS = GAME_PROPS;
        this.MESSAGE_PROPS = MESSAGE_PROPS;
        messegeCoin = new Messege(
                MESSAGE_PROPS.getProperty("coinDisplay"),
                new Font(GAME_PROPS.getProperty("font"),Integer.parseInt(GAME_PROPS.getProperty("playerStats.fontSize"))),
                IOUtils.parseCoords(GAME_PROPS.getProperty("coinStat")), coin, false
        );
        messegeHealth = new Messege(
                MESSAGE_PROPS.getProperty("healthDisplay"),
                new Font(GAME_PROPS.getProperty("font"),Integer.parseInt(GAME_PROPS.getProperty("playerStats.fontSize"))),
                IOUtils.parseCoords(GAME_PROPS.getProperty("healthStat")), health, false
        );
    }
    public void show(Input input){
        if(input.getMouseX()>playerPos.x){
            playerRight.draw(playerPos.x,playerPos.y);
        }
        else if(input.getMouseX()<playerPos.x){
            playerLeft.draw(playerPos.x,playerPos.y);
        }
        messegeCoin.show();
        messegeHealth.show();
    }
    public void setterPosx (double x){
        playerPos = new Point(x,playerPos.y);
    }
    public void setterPosy (double y){
        playerPos = new Point(playerPos.x,y);
    }
    public void setterBounds(Rectangle bounds){
        this.bounds = bounds;
    }
    public double getterPosx (){
        return playerPos.x;
    }
    public double getterPosy (){
        return playerPos.y;
    }
    public double getterSpeed(){
        return speed;
    }
    public Rectangle getterBounds(){
        return bounds;
    }
    public Rectangle getPlayerPos(Input input){
        if(input.getMouseX()>playerPos.x){
            return playerLeft.getBoundingBoxAt(playerPos);
        }
        else return playerRight.getBoundingBoxAt(playerPos);
    }
}
