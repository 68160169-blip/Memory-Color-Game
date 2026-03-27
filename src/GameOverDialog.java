import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GameOverDialog extends JDialog {

    // รับค่า parent (หน้าต่างหลัก), คะแนน, และคำสั่งที่จะให้ทำตอนกดปุ่ม
    public GameOverDialog(JFrame parent, int score, Runnable onPlayAgain) {
        super(parent, true); // ตั้งเป็น Modal (บังคับให้ผู้เล่นต้องกดหน้าต่างนี้ก่อน)
        setUndecorated(true); // เอาขอบหน้าต่าง (ปุ่มกากบาท/ย่อขยาย) ออก
        setSize(350, 250);
        setLocationRelativeTo(parent); // ให้อยู่ตรงกลางของหน้าต่างเกมพอดี

        // ตั้งค่าหน้าต่างให้โปร่งแสงนิดๆ (ถ้า Java เครื่องนั้นรองรับ)
        setBackground(new Color(18, 20, 32, 240));

        // สร้าง Panel หลักและใส่ขอบสีแดง
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(18, 20, 32, 0)); // โปร่งใสเพื่อใช้สีของ Dialog
        panel.setBorder(BorderFactory.createLineBorder(new Color(255, 80, 100), 3)); // ขอบสีแดงหนา 3px

        // --- ส่วนหัว: ตัวอักษร GAME OVER ---
        JLabel titleLabel = new JLabel("GAME OVER", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        titleLabel.setForeground(new Color(255, 80, 100)); // สีแดง Neon
        titleLabel.setBorder(new EmptyBorder(30, 0, 10, 0));

        // --- ส่วนกลาง: โชว์คะแนน ---
        JLabel scoreLabel = new JLabel("FINAL SCORE: " + score, SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Monospaced", Font.BOLD, 20));
        scoreLabel.setForeground(Color.WHITE);

        // --- ส่วนล่าง: ปุ่ม PLAY AGAIN ---
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(18, 20, 32, 0));
        buttonPanel.setBorder(new EmptyBorder(20, 0, 30, 0));

        JButton playAgainBtn = new JButton("PLAY AGAIN");
        playAgainBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        playAgainBtn.setBackground(new Color(0, 255, 170)); // สีเขียว Neon
        playAgainBtn.setForeground(new Color(18, 20, 32));
        playAgainBtn.setFocusPainted(false);
        playAgainBtn.setBorderPainted(false);
        playAgainBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        playAgainBtn.setPreferredSize(new Dimension(180, 40));

        // เมื่อกดปุ่มนี้ ให้ปิดหน้าต่าง Game Over แล้วรันคำสั่งเริ่มเกมใหม่
        playAgainBtn.addActionListener(e -> {
            dispose(); // ปิดหน้าต่าง
            onPlayAgain.run(); // สั่งรันโค้ดเริ่มเกม
        });

        buttonPanel.add(playAgainBtn);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(scoreLabel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }
}