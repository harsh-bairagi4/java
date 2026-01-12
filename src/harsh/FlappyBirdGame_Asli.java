package harsh;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBirdGame_Asli extends JPanel implements ActionListener, KeyListener {
    private int birdY;
    private int velocity;
    private int gravity;
    private int gapHeight;
    private int score;

    private boolean gameOver;
    private Timer timer;

    private int pipeX;
    private int pipeWidth;
    private int pipeHeight;
    private int pipeGap;

    public FlappyBirdGame_Asli() {
        birdY = 300;
        velocity = 0;
        gravity = 1;
        gapHeight = 150;
        score = 0;

        gameOver = false;
        timer = new Timer(20, this);

        pipeX = 400;
        pipeWidth = 50;
        pipeHeight = 300;
        pipeGap = 200;

        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);
        startGame();
    }

    public void startGame() {
        birdY = 300;
        velocity = 0;
        score = 0;
        gameOver = false;
        pipeX = 400;
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, pipeWidth, pipeHeight);
        g.fillRect(pipeX, pipeHeight + pipeGap, pipeWidth, getHeight() - (pipeHeight + pipeGap));
        g.setColor(Color.RED);
        g.fillRect(100, birdY, 30, 30);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 24));
        g.drawString("Score: " + score, 20, 30);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", getWidth() / 2 - 150, getHeight() / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 24));
            g.drawString("Press SPACE to restart", getWidth() / 2 - 120, getHeight() / 2 + 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            velocity += gravity;
            birdY += velocity;

            if (birdY >= getHeight() || birdY <= 0) {
                gameOver = true;
            }

            pipeX -= 5;
            if (pipeX + pipeWidth < 0) {
                pipeX = getWidth();
                pipeHeight = (int) (Math.random() * 300) + 100;
                score++;
            }

            if (birdY + 30 >= getHeight() || birdY <= 0 ||
                    (birdY + 30 >= pipeHeight && pipeX <= 130 && pipeX + pipeWidth >= 100) ||
                    (birdY <= pipeHeight + pipeGap && pipeX <= 130 && pipeX + pipeWidth >= 100)) {
                gameOver = true;
            }
        }

        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameOver) {
            velocity = -15;
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE && gameOver) {
            startGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBirdGame_Asli game = new FlappyBirdGame_Asli();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
