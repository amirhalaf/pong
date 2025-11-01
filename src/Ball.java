

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class Ball {
    public double x, y;
    public int width = 4, height = 4;
    public double dx, dy;
    public double speed = 3;

    private Random random = new Random();

    public Ball(int x, int y) {
        resetBall();
    }

    public void tick() {
        x += dx * speed;
        y += dy * speed;

        // Rebater no topo e no fundo
        if (y + height >= Game.HEIGHT || y < 0) {
            dy *= -1;
        }

        Rectangle rect = new Rectangle((int) x, (int) y, width, height);
        Rectangle playerRect = new Rectangle(Game.player.x, Game.player.y, Game.player.width, Game.player.height);
        Rectangle enemyRect = new Rectangle(Game.enemy.x, Game.enemy.y, Game.enemy.width, Game.enemy.height);

        // --- Colisão com o jogador ---
        if (rect.intersects(playerRect)) {
            double hitPos = (y + height / 2) - (Game.player.y + Game.player.height / 2);
            dy = hitPos / (Game.player.height / 2); // muda o ângulo conforme onde bate
            dx = 1; // sempre vai pro oponente
            speed = 3 + Math.abs(dy) * 2; // se bater na ponta, vai mais rápido
        }

        // --- Colisão com o inimigo ---
        else if (rect.intersects(enemyRect)) {
            double hitPos = (y + height / 2) - (Game.enemy.y + Game.enemy.height / 2);
            dy = hitPos / (Game.enemy.height / 2);
            dx = -1; // sempre volta pro player
            speed = 3 + Math.abs(dy) * 2;
        }

        // --- Pontuação ---
        if (x < 0) {
            Game.enemyScore++;
            resetBall();
        } else if (x > Game.WIDTH) {
            Game.playerScore++;
            resetBall();
        }
    }

    public void resetBall() {
        x = Game.WIDTH / 2 - width / 2;
        y = Game.HEIGHT / 2 - height / 2;

        // direção inicial aleatória, mas com sentido lógico
        dx = random.nextBoolean() ? 1 : -1;
        dy = (random.nextDouble() * 2 - 1) * 0.7; // levemente inclinado pra cima ou baixo
        speed = 3;
    }

    public void render(Graphics g) {
        g.setColor(Color.white);
        g.fillRect((int) x, (int) y, width, height);
    }
}