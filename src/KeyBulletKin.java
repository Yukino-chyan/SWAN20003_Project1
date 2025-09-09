import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;

public class KeyBulletKin {
    private Point pos;
    private Image keyBulletKinImage = new Image("res/key_bullet_kin.png");
    private final Rectangle rect;
    public KeyBulletKin(Point pos) {
        this.pos = pos;
        rect = keyBulletKinImage.getBoundingBoxAt(pos);
    }
    public void show() {
        keyBulletKinImage.draw(pos.x, pos.y);
    }
}
