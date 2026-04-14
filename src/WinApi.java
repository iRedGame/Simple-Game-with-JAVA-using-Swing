
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WinApi extends JFrame {

    static class myrect extends JPanel{
        
        int enemyX = 600;
        int enemyY = 340;
        int actorX = 50;
        int actorY = 350;
        boolean jump, fall = false;
        int velY = 0;
        int score = 0;
        boolean gameover = false;
        
        Rectangle player = new Rectangle(actorX, actorY, 50, 50);
        Rectangle enemy = new Rectangle(enemyX, enemyY, 50, 60);

        Timer timer;
        
        public myrect() {
            setFocusable(true);
            
            Timer addScore = new Timer(1000, (ActionEvent e) -> {
                score++;
            });
            
            Timer time = new Timer(1000, (ActionEvent e) -> {
                fall = true;
                score += 2;
                System.out.println("1seg");
            });

            addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode() == KeyEvent.VK_SPACE && jump == false) {
                        System.out.println("hei" + e.getKeyCode());
                        jump = true;
                        player.y -= 80;
                        time.start();
                    }
                }
            });
            
            timer = new Timer(16, (ActionEvent e) -> {
                if(fall) {
                    velY += 1;
                    player.y += velY;
                    jump = false;

                    if(player.y >= 350) {
                        player.y = 350;
                        velY = 0;
                        fall = false;
                        time.stop();
                    }
                }

                enemy.x += -10;

                if(enemy.x <= -50) {
                    enemy.x = 850;
                }

                Rectangle nextPosition = new Rectangle(player);
                addScore.start();
                if(nextPosition.intersects(enemy)) {
                    enemy.x = player.x;
                    addScore.stop();
                    gameover = true; 
                }

                repaint();
            });

            timer.start();
        }

        JButton btn = new JButton("Play Again");

        public void btnRetry() {
            btn.setBounds(300, 250, 150, 50);
            btn.setBackground(Color.RED);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setFocusPainted(false);
            btn.setVisible(true);
            btn.addActionListener(e -> {
                gameover = false;
                player.x = actorX;
                score = 0;
                btn.setVisible(false);
                timer.start();
            });
            add(btn);
        }
        
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if(gameover == true) {
                timer.stop();
                g.setColor(Color.BLACK);
                g.fillRect(0, 0, 800, 600);
                enemy.x = -800;
                player.x = -800;
                btnRetry();

                g.setFont(new Font("Arial", Font.BOLD, 20));
                g.setColor(Color.WHITE);
                g.drawString("You Score: " + score, 310, 200);
            }

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("score: " + score, 10, 40);

            g.setColor(Color.BLACK);
            g.fillRect(0, 400, 800, 200);
            g.setColor(Color.BLUE);
            g.fillRect(player.x, player.y, player.width, player.height);
            g.setColor(Color.RED);
            g.fillRect(enemy.x, enemy.y, enemy.width, enemy.height);

        }

    }
    public WinApi() {
        setTitle("my win");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

    }
    public static void main(String[] args) {
        WinApi wc = new WinApi();
        wc.setContentPane(new myrect());
        
        myrect painel = new myrect();

        wc.setVisible(true);
        painel.requestFocusInWindow();
    }
}
