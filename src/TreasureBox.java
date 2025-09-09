import bagel.Image;
import bagel.util.Point;

public class TreasureBox {
    private Point pos;
    private Image treasureBoxImage = new Image("res/treasure_box.png");
    private int num;
    TreasureBox(Point pos,int num) {
        this.pos = pos;
        this.num = num;
    }
    public void show() {
        treasureBoxImage.draw(pos.x, pos.y);
    }
}

