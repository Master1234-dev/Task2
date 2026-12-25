package bezier;
import javax.swing.JFrame;

public class BezierApp extends JFrame {

    private static final int WINDOW_WIDTH  = 800;
    private static final int WINDOW_HEIGHT = 800;

    public BezierApp() {
        setTitle("Bezier curves");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new BezierPanel());
        setVisible(true);
    }
}