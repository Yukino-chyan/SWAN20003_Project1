import bagel.Image;
import bagel.util.Point;

public class Wall {

    private Point pos;
    private Image wallImage = new Image("res/wall.png");
    Wall(Point pos) {
        this.pos = pos;
    }
    public void show() {
        wallImage.draw(pos.x, pos.y);
    }
}
