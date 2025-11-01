

import java.awt.Color;
import java.awt.Graphics;

public class Player {
    public int x, y;
    public int width = 10, height = 40;
    public double speed = 1.5;

    public Player(int x, int y) {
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
        if (y < 0) y = 0;
        if (y + height > Game.HEIGHT) y = Game.HEIGHT - height;
    }

    public void render(Graphics g) {
        g.setColor(Color.white);
        g.fillRect(x, y, width, height);
    }
}



/*public class Player {
	public int x, y;
	public int width = 10, height = 40;
	public boolean up, down;
	public int speed = 2;

	public Player(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public void tick() {
		if (up) y -= speed;
		else if (down) y += speed;

		// limites
		if (y < 0) y = 0;
		if (y + height > Game.HEIGHT) y = Game.HEIGHT - height;
	}

	public void render(Graphics g) {
		g.setColor(Color.white);
		g.fillRect(x, y, width, height);
	}
}*/
