import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Card extends JButton {
    private int id;
    private Color baseColor;
    private Color flashColor;
    private Color hoverColor;

    private boolean isFlashing = false;
    private boolean isHovered = false;

    public Card(int id, Color baseColor, Color flashColor) {
        this.id = id;
        this.baseColor = baseColor;
        this.flashColor = flashColor;

        // สีตอนเอาเมาส์ไปชี้ (สว่างขึ้นจากสีเดิมนิดหน่อย)
        this.hoverColor = new Color(
                Math.min(baseColor.getRed() + 30, 255),
                Math.min(baseColor.getGreen() + 30, 255),
                Math.min(baseColor.getBlue() + 30, 255)
        );

        // ลบพื้นหลังและขอบแบบเก่าของ Java ออกให้หมด
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR)); // เปลี่ยนเมาส์เป็นรูปมือ

        // ตรวจจับการชี้เมาส์
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint(); // วาดปุ่มใหม่เมื่อเมาส์เข้า
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint(); // วาดปุ่มใหม่เมื่อเมาส์ออก
            }
        });
    }

    public int getId() {
        return id;
    }

    public void flash() {
        isFlashing = true;
        repaint();
        // ลดเวลาให้ไฟกระพริบเร็วขึ้น ดูตื่นเต้นเหมือนเกมตู้
        Timer timer = new Timer(300, e -> {
            isFlashing = false;
            repaint();
        });
        timer.setRepeats(false);
        timer.start();
    }

    // ฟังก์ชันนี้คือหัวใจของการทำ UI ให้สวย (วาดปุ่มเอง)
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // เปิด Anti-aliasing ให้ขอบเนียน ไม่แตกเป็นเม็ดพิกเซล
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // เลือกสีตามสถานะ (กระพริบ > เมาส์ชี้ > ปกติ)
        if (isFlashing) {
            g2.setColor(flashColor);
        } else if (isHovered) {
            g2.setColor(hoverColor);
        } else {
            g2.setColor(baseColor);
        }

        // วาดรูปสี่เหลี่ยมขอบมน (ความโค้ง 40)
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);

        // วาดเส้นขอบด้านในให้ดูมีมิติเงาสะท้อน (สีขาวโปร่งใส)
        g2.setStroke(new BasicStroke(3f));
        g2.setColor(new Color(255, 255, 255, 60));
        g2.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 40, 40);

        g2.dispose();
        super.paintComponent(g);
    }
}