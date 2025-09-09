import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;

public class TreasureBox {
    private Point pos;
    private Image treasureBoxImage = new Image("res/treasure_box.png");
    private int num;
    private Rectangle rect;
    TreasureBox(Point pos,int num) {
        this.pos = pos;
        this.num = num;
        this.rect = treasureBoxImage.getBoundingBoxAt(pos);
    }
    public void show() {
        treasureBoxImage.draw(pos.x, pos.y);
    }
}

