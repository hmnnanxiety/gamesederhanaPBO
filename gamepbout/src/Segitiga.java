import java.awt.*;

public class Segitiga {
    public int x, y;

    public Segitiga(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Polygon getPolygon() {
        return new Polygon(
                new int[]{x, x + 25, x + 50},
                new int[]{y + 50, y, y + 50},
                3
        );
    }

    public void gerak(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void gambar(Graphics g) {
        g.setColor(Color.RED);
        g.fillPolygon(getPolygon());
    }

    public Rectangle getBounds() {
        return getPolygon().getBounds();
    }
}
