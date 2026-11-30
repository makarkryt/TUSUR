import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import javax.swing.JPanel;

public class DrawingPanel extends JPanel {

    private double angle = 0; // Текущий угол поворота отрезка (в радианах)
    private double pivotPosition = 0; // Расстояние точки вращения от начала отрезка (в пикселях)
    private int segmentLength; // Длина отрезка в пикселях
    private double rotationSpeed; // Скорость изменения угла за один кадр анимации
    private double pivotSpeed; // Скорость перемещения точки вдоль отрезка (пикселей за кадр)
    private boolean movingForward = true; // Флаг направления движения точки (true — к концу, false — к началу)

    public DrawingPanel() {
        this(100, 0.05, 2.0);
    }

    public DrawingPanel(int segmentLength, double rotationSpeed, double pivotSpeed) {
        this.segmentLength = segmentLength;
        this.rotationSpeed = rotationSpeed;
        this.pivotSpeed = pivotSpeed;
        
        setBackground(Color.WHITE);
    }

    // --- Геттеры и Сеттеры для всех полей ---

    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getPivotPosition() {
        return pivotPosition;
    }

    public void setPivotPosition(double pivotPosition) {
        this.pivotPosition = pivotPosition;
    }

    public int getSegmentLength() {
        return segmentLength;
    }

    public void setSegmentLength(int segmentLength) {
        this.segmentLength = segmentLength;
    }

    public double getRotationSpeed() {
        return rotationSpeed;
    }

    public void setRotationSpeed(double rotationSpeed) {
        this.rotationSpeed = rotationSpeed;
    }

    public double getPivotSpeed() {
        return pivotSpeed;
    }

    public void setPivotSpeed(double pivotSpeed) {
        this.pivotSpeed = pivotSpeed;
    }

    public boolean isMovingForward() {
        return movingForward;
    }

    public void setMovingForward(boolean movingForward) {
        this.movingForward = movingForward;
    }

    // --- Логика анимации ---

    public void updateState() {
        angle += rotationSpeed;

        if (movingForward) {
            pivotPosition += pivotSpeed;
            if (pivotPosition >= segmentLength) {
                pivotPosition = segmentLength;
                movingForward = false;
            }
        } else {
            pivotPosition -= pivotSpeed;
            if (pivotPosition <= 0) {
                pivotPosition = 0;
                movingForward = true;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        AffineTransform originalTransform = g2d.getTransform();

        g2d.translate(centerX, centerY);
        
        double offsetFromCenter = pivotPosition - (segmentLength / 2.0);
        g2d.translate(offsetFromCenter, 0);
        g2d.rotate(angle);

        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(
            (int)(-pivotPosition), 0, 
            (int)(segmentLength - pivotPosition), 0
        );

        g2d.setColor(Color.RED);
        g2d.fillOval(-5, -5, 10, 10);

        g2d.setTransform(originalTransform);
    }
}