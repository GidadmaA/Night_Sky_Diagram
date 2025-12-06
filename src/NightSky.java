import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.Dimension;
import java.util.Random;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Line2D;
import java.awt.geom.QuadCurve2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

class NightSkyMountains extends JPanel {
    Random rnd = new Random();
    public NightSkyMountains() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(3));
        int width = getWidth();
        int height = getHeight();

        // DARK NIGHT SKY BACKGROUND
        g2d.setColor(new Color(5, 5, 25));
        g2d.fill(new Rectangle2D.Double(0, 0, width, height));

        // BIG MOON
        g2d.setColor(new Color(240, 240, 200));
        g2d.fill(new Ellipse2D.Double(width - 300, 60, 180, 180));

        // MANY STARS
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 180; i++) {
            int x = rnd.nextInt(width);
            int y = rnd.nextInt(height / 2);
            int s = rnd.nextInt(3) + 1;
            g2d.fill(new Ellipse2D.Double(x, y, s, s));
        }

        // MOUNTAINS (using QUAD CURVES to shape them)
        g2d.setStroke(new BasicStroke(2));
        // Mountain 1 (left)
        g2d.setColor(new Color(40, 40, 70));
        QuadCurve2D m1 = new QuadCurve2D.Double(
                0, height - 200,           // left ground
                width / 4, height - 500,   // peak
                width / 2, height - 200    // right ground
        );
        g2d.fill(m1);
        // Mountain 2 (middle)
        g2d.setColor(new Color(60, 60, 90));
        QuadCurve2D m2 = new QuadCurve2D.Double(
                width / 4, height - 200,
                width / 2, height - 550,
                width * 3 / 4, height - 200
        );
        g2d.fill(m2);
        // Mountain 3 (right)
        g2d.setColor(new Color(50, 50, 80));
        QuadCurve2D m3 = new QuadCurve2D.Double(
                width / 2, height - 200,
                width * 3 / 4, height - 480,
                width, height - 200
        );
        g2d.fill(m3);

        // SNOW ON PEAKS (simple lines)
        g2d.setColor(Color.WHITE);
        g2d.draw(new Line2D.Double(width / 4, height - 500, width / 4 + 40, height - 470));
        g2d.draw(new Line2D.Double(width / 2, height - 550, width / 2 + 40, height - 520));
        g2d.draw(new Line2D.Double(width * 3 / 4, height - 480, width * 3 / 4 + 40, height - 450));

        // GROUND
        g2d.setColor(new Color(15, 40, 30));
        g2d.fill(new Rectangle2D.Double(0, height - 200, width, 200));
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Night Sky With Mountains");
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setSize(screen);
        frame.add(new NightSkyMountains());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
