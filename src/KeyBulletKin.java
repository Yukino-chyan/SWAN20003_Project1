import bagel.Image;
import bagel.util.Point;

public class KeyBulletKin {
    private Point pos;
    private Image keyBulletKinImage = new Image("res/key_bullet_kin.png");
    public KeyBulletKin(Point pos) {
        this.pos = pos;
    }
    public void show() {
        keyBulletKinImage.draw(pos.x, pos.y);
    }
}
