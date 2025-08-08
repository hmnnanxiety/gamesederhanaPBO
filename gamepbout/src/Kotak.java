import java.awt.*;

public class Kotak {
    public Rectangle rect;

    public Kotak(int x, int y, int width, int height) {
        rect = new Rectangle(x, y, width, height);
    }

    public void gerak(int dx, int dy) {
        rect.x += dx;
        rect.y += dy;
    }

    public void gambar(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(rect.x, rect.y, rect.width, rect.height);
    }
}
