import bagel.Image;
import bagel.util.Point;
public class Restart_Area {
    private Point restartPos;
    private Image restartImage = new Image("res/restart_area.png");
    public Restart_Area(Point restartPos) {
        this.restartPos = restartPos;
    }
    public void show (){
        restartImage.draw(restartPos.x, restartPos.y);
    }
}
