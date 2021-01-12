package zombie_Server;


import java.awt.*;

public class Zombie {
    private int x, y, size, acc, id, zomID;
    private int velX = acc, velY = acc, hp = 10;
    private int[][] playerData;
    private Zombie[] zombieData;
    private boolean alive = true;

    public Zombie(int x, int y, int size, int acc, int id, int[][] playerData, int zomID) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.id = id;
        this.acc = acc;
        this.zomID = zomID;
        this.playerData = playerData;
    }

    public void setZombieData(Zombie[] zombieData) {
        this.zombieData = zombieData;
    }

    public void update() {
        nearestPlayer();
        move(id);
    }

    private void nearestPlayer() {
//        calculation for nearest player

    }

    public void move(int id) {

        colliding();
            if (Math.abs(this.x - playerData[id][0]) < 21) {
                x += 0;
            } else if (this.x < playerData[id][0]) {
                x += velX;
            }

            if (Math.abs(this.x - playerData[id][0]) < 21) {
                x += 0;
            } else if (this.x > playerData[id][0]) {
                x += velX;
            }

            if (Math.abs(this.y - playerData[id][1]) < 21) {
                y += 0;
            } else if (this.y < playerData[id][1]) {
                y += velY;
            }

            if (Math.abs(this.y - playerData[id][1]) < 21) {
                y += 0;
            } else if (this.y > playerData[id][1]) {
                y += velY;
            }
    }

    private void colliding() {
        if (this.x < playerData[id][0]) {
            velX = acc;
        }

        if (this.x > playerData[id][0]) {
            velX = (-acc);
        }


        if (this.y < playerData[id][1]) {
            velY = acc;
        }

        if (this.y > playerData[id][1]) {
            velY = (-acc);
        }

        for (Zombie tempObject : zombieData) {
            if (getBounds().intersects(tempObject.getBounds())) {
                if (zomID != tempObject.getZomID()) {
                    velX = 0;
                    if (y < playerData[id][1]) {
                        velY = acc;
                    }

                    if (y > playerData[id][1]) {
                        velY = (-acc);
                    }


                }
            }
            if (getBounds2().intersects(tempObject.getBounds2())) {
                if (zomID != tempObject.getZomID()) {
                    velY = 0;

                    if (this.x < playerData[id][0]) {
                        velX = acc;
                    }

                    if (this.x > playerData[id][0]) {
                        velX = (-acc);
                    }
                }
            }

        }
    }

    private void test(int id) {
        if (this.x < playerData[id][0]) {
            velX = acc;
        }

        if (this.x > playerData[id][0]) {
            velX = (-acc);
        }


        if (this.y < playerData[id][1]) {
            velY = acc;
        }

        if (this.y > playerData[id][1]) {
            velY = (-acc);
        }


        for (Zombie tempObject : zombieData) {
            if (zomID != tempObject.zomID){
                if (((getBounds().intersects(tempObject.getBounds())))) {

                    if (Math.abs(this.y - playerData[id][1]) < 21) {
                        y += 0;
                    } else if (this.y < playerData[id][1]) {
                        y += velY;
                    }

                    if (Math.abs(this.y - playerData[id][1]) < 21) {
                        y += 0;
                    } else if (this.y > playerData[id][1]) {
                        y += velY;
                    }

                } else if ((getBounds2().intersects(tempObject.getBounds2()))) {
                    if (Math.abs(this.x - playerData[id][0]) < 21) {
                        x += 0;
                    } else if (this.x < playerData[id][0]) {
                        x += velX;
                    }

                    if (Math.abs(this.x - playerData[id][0]) < 21) {
                        x += 0;
                    } else if (this.x > playerData[id][0]) {
                        x += velX;
                    }
                } else {
                    if (Math.abs(this.x - playerData[id][0]) < 21) {
                        x += 0;
                    } else if (this.x < playerData[id][0]) {
                        x += velX;
                    }

                    if (Math.abs(this.x - playerData[id][0]) < 21) {
                        x += 0;
                    } else if (this.x > playerData[id][0]) {
                        x += velX;
                    }
                    if (Math.abs(this.y - playerData[id][1]) < 21) {
                        y += 0;
                    } else if (this.y < playerData[id][1]) {
                        y += velY;
                    }

                    if (Math.abs(this.y - playerData[id][1]) < 21) {
                        y += 0;
                    } else if (this.y > playerData[id][1]) {
                        y += velY;
                    }
                }
            }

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

    public int getSize() {
        return size;
    }

    public int getZomID() {
        return zomID;
    }

    public int getVelX() {
        return velX;
    }

    public int getVelY() {
        return velY;
    }

    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, size, size);
    }

    public Rectangle getBounds() {
        int bx = x + getVelX(), by = y, bw = size + getVelX() / 2, bh = size;
        return new Rectangle(bx, by, bw, bh);
    }

    public Rectangle getBounds2() {
        int bx = x, by = y + getVelY(), bw = size, bh = size + getVelY() / 2;
        return new Rectangle(bx, by, bw, bh);
    }

    public boolean isAlive() {
        return alive;
    }
}
