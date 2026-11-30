import javax.swing.*;

public class App {
    public static void main(String[] args) {
        try {
            SwingUtilities.invokeLater(() -> {
                try {
                    MainWindow frame = new MainWindow(
                        "Вариант 5: Вращение отрезка", 
                        800,
                        600,              
                        360, 
                        360,
                        50
                    );
                    
                    frame.setVisible(true);
                } catch (Exception e) {
                    error(new IllegalArgumentException("Ошибка инициализации GUI: " + e.getMessage()));
                }
            });
        } catch (IllegalArgumentException e) {
            error(e);
        }
    }

    private static void error(IllegalArgumentException e) {
        System.out.println("Произошла ошибка: " + e.getMessage());
    } 
}