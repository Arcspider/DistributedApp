package THE_GAME;

import java.awt.*;

public class Zombie extends GameObject {
    private Player target;
    private float acc = 1.5f;

    public Zombie(int x, int y, ID id, Player target) {
        super(x, y, id);
        this.target = target;
    }

    @Override
    public void tick() {
        target = nearestPlayer();
        move(target);
    }
    //TODO: Find other players, to mark as target
    private Player nearestPlayer() {

        return pp;
    }

    private  void move(Player target){
        if(this.x < target.x ) {
            x += acc;
        }

        if(this.x > target.x ) {
            x-= acc;
        }

        if(this.y < target.y) {
            y += acc;
        }

        if(this.y > target.y) {
            y -= acc;
        }

    }



    @Override
    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect((int)x, (int)y, 20, 20);
    }
}
