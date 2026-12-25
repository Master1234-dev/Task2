package bezier;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public class BezierPanel extends JPanel {

    private static final int STEPS_PER_SEGMENT = 100;

    private static final int GRAB_RADIUS = 8;

    private static final int POINT_RADIUS = 4;

    private final List<Point> points = new ArrayList<>();
    private int draggedIndex = -1;

    public BezierPanel() {
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int hit = findPoint(e.getPoint());
                if (hit >= 0) {
                    draggedIndex = hit;
                } else {
                    points.add(e.getPoint());
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                draggedIndex = -1;
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (draggedIndex >= 0) {
                    points.set(draggedIndex, e.getPoint());
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawControlPolygon(g2d);
        drawBezier(g2d);
        drawControlPoints(g2d);
    }

    private void drawControlPolygon(Graphics2D g2d) {
        if (points.size() < 2) return;

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.setStroke(new BasicStroke(1f));
        for (int i = 1; i < points.size(); i++) {
            Point a = points.get(i - 1);
            Point b = points.get(i);
            g2d.drawLine(a.x, a.y, b.x, b.y);
        }
    }

    private void drawBezier(Graphics2D g2d) {
        if (points.size() < 2) return;

        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(2f));

        int steps = Math.max(STEPS_PER_SEGMENT,
                STEPS_PER_SEGMENT * (points.size() - 1));

        Point2D prev = BezierMath.deCasteljau(points, 0.0);
        for (int k = 1; k <= steps; k++) {
            double t = (double) k / steps;
            Point2D cur = BezierMath.deCasteljau(points, t);
            g2d.drawLine((int) prev.getX(), (int) prev.getY(),
                    (int) cur.getX(),  (int) cur.getY());
            prev = cur;
        }
    }

    private void drawControlPoints(Graphics2D g2d) {
        g2d.setColor(Color.RED);
        for (Point p : points) {
            g2d.fillOval(p.x - POINT_RADIUS,
                    p.y - POINT_RADIUS,
                    2 * POINT_RADIUS,
                    2 * POINT_RADIUS);
        }
    }

    private int findPoint(Point p) {
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i).distance(p) <= GRAB_RADIUS) {
                return i;
            }
        }
        return -1;
    }
}