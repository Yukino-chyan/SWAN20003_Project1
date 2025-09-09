import bagel.Image;
import bagel.util.Point;

public class River {
    private Point pos;
    private Image riverImage = new Image("res/river.png");
    River(Point pos) {
        this.pos = pos;
    }
    public void show() {
        riverImage.draw(pos.x, pos.y);
    }
}
