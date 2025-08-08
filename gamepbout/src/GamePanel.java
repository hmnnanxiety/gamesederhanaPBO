import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements KeyListener {
    Kotak kotak;
    Segitiga segitiga;
    String pesan = "";

    public GamePanel() {
        kotak = new Kotak(50, 50, 50, 50);
        segitiga = new Segitiga(200, 200);
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        kotak.gambar(g);
        segitiga.gambar(g);

        if (!pesan.isEmpty()) {
            g.setColor(Color.BLACK);
            g.drawString(pesan, kotak.rect.x, kotak.rect.y);
        }
    }

    private void cekTabrakan() {
        if (kotak.rect.intersects(segitiga.getBounds())) {
            pesan = "Sukses";
        } else {
            pesan = "";
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Kotak
        switch (key) {
            case KeyEvent.VK_UP -> kotak.gerak(0, -10);
            case KeyEvent.VK_DOWN -> kotak.gerak(0, 10);
            case KeyEvent.VK_LEFT -> kotak.gerak(-10, 0);
            case KeyEvent.VK_RIGHT -> kotak.gerak(10, 0);
        }

        // Segitiga
        switch (key) {
            case KeyEvent.VK_W -> segitiga.gerak(0, -10);
            case KeyEvent.VK_A -> segitiga.gerak(0, 10);
            case KeyEvent.VK_D -> segitiga.gerak(-10, 0);
            case KeyEvent.VK_S -> segitiga.gerak(10, 0);
        }

        cekTabrakan();
        repaint();
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
