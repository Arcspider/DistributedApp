package zombie_Server;



import java.awt.*;

public class Zombie {
    private int x, y, size, acc, id;
    private int velX = 0, velY = 0;
    private int[][] playerData;

    public Zombie(int x, int y, int size,int acc, int id, int[][] playerData) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.id = id;
        this.acc = acc;
        this.playerData = playerData;
    }

    public void update(){
        nearestPlayer();
        move(id);
    }

    private void nearestPlayer() {
//        calculation for nearest player

    }
 
    public void move(int id) {
        if(Math.abs(this.x - playerData[id][0]) < 21){
            x += 0;
        }else if (this.x < playerData[id][0] ) {
            x += acc;
        }

        if(Math.abs(this.x - playerData[id][0]) < 21){
            x += 0;
        }else if (this.x > playerData[id][0]) {
            x -= acc;
        }

        if(Math.abs(this.y - playerData[id][1]) < 21){
            x += 0;
        }else if (this.y < playerData[id][1]) {
            y += acc;
        }

        if(Math.abs(this.y - playerData[id][1]) < 21){
            x += 0;
        }else if (this.y > playerData[id][1]) {
            y -= acc;
        }

    }


    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, size,size);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
}
