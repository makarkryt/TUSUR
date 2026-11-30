import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.Timer;

public class MainWindow extends JFrame {

    private final DrawingPanel drawingPanel;
    private Timer timer;
    private int fps;
    public MainWindow(String title, int width, int height, int minWidth, int minHeight, int fps) {
        super(title); 
        this.fps = fps;
        setSize(width, height);
        setMinimumSize(new Dimension(minWidth, minHeight));
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.drawingPanel = new DrawingPanel();
        add(this.drawingPanel);

        setupAnimation();
    }
    public MainWindow(){
        this("Вариант 5: Вращение отрезка", 800,600,360, 360,50 );
    }
    // 1000/20 = 50; 1000/a = b; a = 1000/b
    private void setupAnimation() {
        timer = new Timer(1000/this.fps, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                drawingPanel.updateState();
                drawingPanel.repaint();
            }
        });
        timer.start();
    }
}