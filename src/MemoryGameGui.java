import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MemoryGameGui extends JFrame implements PlayAble {
    private Game gameLogic;
    private Player player;
    private Card[] cards;

    private JLabel scoreLabel;
    private JLabel statusLabel;
    private JLabel titleLabel;
    private JButton startButton;

    private boolean isPlayerTurn = false;

    // --- โทนสีแบบเกม Modern Arcade ---
    private final Color COLOR_BG = new Color(18, 20, 32); // น้ำเงินเข้มอวกาศ
    private final Color COLOR_TEXT = new Color(240, 244, 248);
    private final Color COLOR_ACCENT = new Color(0, 255, 170); // เขียว Neon

    // สีปุ่มฐาน (ทึบๆ หน่อยเพื่อให้ไฟตอนสว่างเด่นขึ้น)
    private final Color[] BASE_COLORS = {
            new Color(180, 40, 60),    // แดงทึบ
            new Color(30, 160, 80),    // เขียวทึบ
            new Color(40, 100, 200),   // น้ำเงินทึบ
            new Color(200, 160, 20)    // เหลืองทึบ
    };

    // สีไฟตอนกระพริบ (สว่างจ้า)
    private final Color[] FLASH_COLORS = {
            new Color(255, 80, 100),   // แดง Neon
            new Color(80, 255, 120),   // เขียว Neon
            new Color(100, 180, 255),  // น้ำเงิน Neon
            new Color(255, 220, 80)    // เหลือง Neon
    };

    public MemoryGameGui() {
        gameLogic = new Game();
        player = new Player();

        setTitle("Memory Color - Arcade Edition");
        setSize(550, 750); // สูงขึ้นนิดนึงให้ดูโปร่ง
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setupUI();
    }

    private void setupUI() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(COLOR_BG);
        container.setBorder(new EmptyBorder(30, 30, 30, 30));

        // --- ส่วนบน: หัวเกมและคะแนน ---
        JPanel topPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        topPanel.setBackground(COLOR_BG);
        topPanel.setBorder(new EmptyBorder(0, 0, 30, 0));

        titleLabel = new JLabel("MEMORY COLOR", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);

        scoreLabel = new JLabel("SCORE: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Monospaced", Font.BOLD, 22)); // ใช้ฟอนต์แบบดิจิทัล
        scoreLabel.setForeground(COLOR_ACCENT);

        statusLabel = new JLabel("PRESS START", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusLabel.setForeground(new Color(150, 160, 180));

        topPanel.add(titleLabel);
        topPanel.add(scoreLabel);
        topPanel.add(statusLabel);

        // --- ส่วนกลาง: ตารางปุ่ม ---
        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 25, 25)); // ช่องว่าง 25px
        gridPanel.setBackground(COLOR_BG);

        cards = new Card[4];
        for (int i = 0; i < 4; i++) {
            cards[i] = new Card(i, BASE_COLORS[i], FLASH_COLORS[i]);
            final Card currentCard = cards[i];
            cards[i].addActionListener(e -> handleCardClick(currentCard));
            gridPanel.add(cards[i]);
        }

        // --- ส่วนล่าง: ปุ่มเริ่มเกม ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(COLOR_BG);
        bottomPanel.setBorder(new EmptyBorder(30, 0, 0, 0));

        startButton = new JButton("START GAME");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        startButton.setForeground(COLOR_BG);
        startButton.setBackground(COLOR_ACCENT);
        startButton.setFocusPainted(false);
        startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        startButton.setPreferredSize(new Dimension(250, 50)); // กำหนดขนาดปุ่มแนวนอน

        // ลบขอบปุ่ม Start
        startButton.setBorderPainted(false);
        startButton.setOpaque(true);

        startButton.addActionListener(e -> startGame());
        bottomPanel.add(startButton);

        container.add(topPanel, BorderLayout.NORTH);
        container.add(gridPanel, BorderLayout.CENTER);
        container.add(bottomPanel, BorderLayout.SOUTH);

        add(container);
    }

    @Override
    public void startGame() {
        gameLogic.resetGame();
        player.resetScore();
        updateScoreDisplay();
        startButton.setVisible(false);
        startNextRound();
    }

    @Override
    public void gameOver() {
        isPlayerTurn = false;
        statusLabel.setText("!!! GAME OVER !!!");
        statusLabel.setForeground(new Color(255, 80, 80));
        startButton.setText("PLAY AGAIN");
        startButton.setVisible(true);

        // Popup แบบสีเข้ม
        UIManager.put("OptionPane.background", COLOR_BG);
        UIManager.put("Panel.background", COLOR_BG);
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        JOptionPane.showMessageDialog(this, "GAME OVER!\nYour Final Score is " + player.getScore(), "Mission Failed", JOptionPane.PLAIN_MESSAGE);
    }

    private void startNextRound() {
        isPlayerTurn = false;
        gameLogic.addNextColor();
        gameLogic.resetStep();
        statusLabel.setText("MEMORIZE THE SEQUENCE...");
        statusLabel.setForeground(new Color(150, 160, 180));

        playSequence();
    }

    private void playSequence() {
        Timer timer = new Timer(600, new ActionListener() {
            int index = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (index < gameLogic.getSequence().size()) {
                    int cardId = gameLogic.getSequence().get(index);
                    cards[cardId].flash();
                    index++;
                } else {
                    ((Timer) e.getSource()).stop();
                    statusLabel.setText("YOUR TURN!");
                    statusLabel.setForeground(COLOR_ACCENT); // เปลี่ยนเป็นสีเขียวแจ้งให้กด
                    isPlayerTurn = true;
                }
            }
        });
        timer.setInitialDelay(800);
        timer.start();
    }

    private void handleCardClick(Card card) {
        if (!isPlayerTurn) return;

        card.flash();

        boolean isCorrect = gameLogic.checkInput(card.getId());

        if (!isCorrect) {
            gameOver();
        } else {
            if (gameLogic.isRoundComplete()) {
                player.addScore(100 * gameLogic.getSequence().size()); // คะแนนขึ้นทีละ 100 แบบเกมตู้
                updateScoreDisplay();
                startNextRound();
            }
        }
    }

    private void updateScoreDisplay() {
        scoreLabel.setText("SCORE: " + player.getScore());
    }
}