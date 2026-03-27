import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // การเปิด GUI ที่ถูกต้องใน Java ควรใช้ invokeLater
        SwingUtilities.invokeLater(() -> {
            MemoryGameGui game = new MemoryGameGui();
            game.setVisible(true);
        });
    }
}