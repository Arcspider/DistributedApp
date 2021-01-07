package THE_GAME;

import java.awt.*;

public class Zombie extends GameObject {

    private Player target;
    private int timer = 0;
    private float acc = 1.5f;

    public Zombie(int x, int y, ID id, Player target) {
        super(x, y, id);
        this.target = target;
    }


    @Override
    public void tick() {
//        target = nearestPlayer();
        move(target);
        if (Math.abs(this.x - target.getX()) < 22 && Math.abs(this.y - target.getY()) < 22 && target.getHP() >= 0) {
            if (timer == 0) {
                target.attacked();
                timer = 80;
            } else {
                timer--;
            }
        } else if(target.getHP() == 0){
            System.out.println("You are dead!");
        }
    }
    //TODO: Find other players, to mark as target
//    private Player nearestPlayer() {
//
//        return pp;
//    }

    private void move(Player target) {
        if(Math.abs(this.x - target.getX()) < 21){
            x += 0;
        }else if (this.x < target.x + target.getWidth()/2) {
            x += acc;
        }

        if(Math.abs(this.x - target.getX()) < 21){
            x += 0;
        }else if (this.x > target.x + target.getWidth()/2) {
            x -= acc;
        }

        if(Math.abs(this.y - target.getY()) < 21){
            x += 0;
        }else if (this.y < target.y+target.getHeight()/2) {
            y += acc;
        }

        if(Math.abs(this.y - target.getY()) < 21){
            x += 0;
        }else if (this.y > target.y+target.getHeight()/2) {
            y -= acc;
        }

    }


    @Override
    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect((int) x, (int) y, 20, 20);
    }
}
