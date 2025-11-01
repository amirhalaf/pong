

import java.awt.Color;
import java.awt.Graphics;

public class Enemy {
    public int x, y;
    public int width = 10, height = 40;
    public double speed = 1;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void tick() {
        // segue a bola
        if (Game.ball.y + 2 > y + height / 2)
            y += speed;
        else if (Game.ball.y + 2 < y + height / 2)
            y -= speed;

        // limites
        if (y < 0) y = 23;
        if (y + height > Game.HEIGHT) y = Game.HEIGHT - height;
    }

    public void render(Graphics g) {
        g.setColor(Color.white);
        g.fillRect(x, y, width, height);
    }
}
