import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.concurrent.ThreadLocalRandom;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Lab5Task2 {
    private static final int JUMP_DELAY_MS = 1800;

    private int score;
    private final JLabel scoreLabel = new JLabel("Счёт: 0");
    private final JPanel gamePanel = new JPanel();
    private final JButton targetButton = new JButton("Поймай меня!");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Lab5Task2().createAndShowWindow());
    }

    private void createAndShowWindow() {
        JFrame frame = new JFrame("Кликни по кнопке");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setResizable(false);

        JButton resetButton = new JButton("Сброс");
        resetButton.addActionListener(event -> setScore(0));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controls.add(scoreLabel);
        controls.add(resetButton);
        frame.add(controls, BorderLayout.NORTH);

        gamePanel.setLayout(null);
        targetButton.setSize(targetButton.getPreferredSize());
        gamePanel.add(targetButton);
        frame.add(gamePanel, BorderLayout.CENTER);

        Timer jumpTimer = new Timer(JUMP_DELAY_MS, event -> moveTarget());
        targetButton.addActionListener(event -> {
            setScore(score + 1);
            moveTarget();
            // После попадания отсчёт до следующего автоматического прыжка начинается заново.
            jumpTimer.restart();
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        // После показа окна игровая панель уже получила размеры.
        moveTarget();
        jumpTimer.start();
    }

    private void setScore(int newScore) {
        score = newScore;
        scoreLabel.setText("Счёт: " + score);
    }

    private void moveTarget() {
        int buttonWidth = targetButton.getWidth();
        int buttonHeight = targetButton.getHeight();
        int maxX = Math.max(0, gamePanel.getWidth() - buttonWidth);
        int maxY = Math.max(0, gamePanel.getHeight() - buttonHeight);

        ThreadLocalRandom random = ThreadLocalRandom.current();
        int x;
        int y;
        // Если есть выбор, новая позиция должна отличаться от текущей.
        do {
            x = random.nextInt(maxX + 1);
            y = random.nextInt(maxY + 1);
        } while ((maxX > 0 || maxY > 0) && x == targetButton.getX() && y == targetButton.getY());

        targetButton.setBounds(x, y, buttonWidth, buttonHeight);
    }
}
