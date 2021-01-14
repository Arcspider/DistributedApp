package zombie_Server;


import zombie_Client.PlayerData;

import java.awt.*;
import java.util.Random;

public class Zombie {
    private int x, y, size, acc, id, zomID;
    private int velX = acc, velY = acc, hp = 10, timer = 0;
    private int[][] playerData;
    private Zombie[] zombieData;
    private boolean alive = true;
    private Random random = new Random();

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
        move();
    }

    private void nearestPlayer() {
        if (Math.sqrt((playerData[0][0] - x) ^ 2 + (playerData[0][1] - y) ^ 2) < Math.sqrt((playerData[1][0] - x) ^ 2 + (playerData[1][1] - y) ^ 2)) {
            id = 0;
        } else if (Math.sqrt((playerData[0][0] - x) ^ 2 + (playerData[0][1] - y) ^ 2) > Math.sqrt((playerData[1][0] - x) ^ 2 + (playerData[1][1] - y) ^ 2)) {
            id = 1;
        }
    }

    public void move() {
        nearestPlayer();
        if (playerData[id][6] == 1) {
            colliding();
            if (!(timer > 0)) {
                if (Math.abs(this.x - playerData[id][0]) < 17) {
                    x += 0;
                } else if (this.x < playerData[id][0]) {
                    x += velX;
                }

                if (Math.abs(this.x - playerData[id][0]) < 17) {
                    x += 0;
                } else if (this.x > playerData[id][0]) {
                    x += velX;
                }

                if (Math.abs(this.y - playerData[id][1]) < 17) {
                    y += 0;
                } else if (this.y < playerData[id][1]) {
                    y += velY;
                }

                if (Math.abs(this.y - playerData[id][1]) < 17) {
                    y += 0;
                } else if (this.y > playerData[id][1]) {
                    y += velY;
                }
            } else {
                x += velX;
                y += velY;
                timer--;
            }
        } else {
            if (playerData[0][6] == 0) {
                id = 1;
            } else {
                id = 0;
            }
        }

    }

    private void colliding() {
        if (!(timer > 0)) {
            if (this.x < playerData[id][0]) {
                velX = acc;
            } else if (this.x > playerData[id][0]) {
                velX = (-acc);
            }


            if (this.y < playerData[id][1]) {
                velY = acc;
            } else if (this.y > playerData[id][1]) {
                velY = (-acc);
            }

        }
        //This is far from finished but this is where zombies check to bite people.
        if (this.x + 19 > playerData[id][0] && this.x < playerData[id][0] + 23) {
            if (this.y + 19 > playerData[id][1] && this.y < playerData[id][1] + 23) {
                if (playerData[id][5] == 0) {
                    if (playerData[id][4] > 0) {
                        playerData[id][4]--;
                        playerData[id][5] = 60;
                    }
                }

            }
        }

        for (Zombie tempObject : zombieData) {
            if (tempObject != null && !(timer > 0) && (getBoundsX().intersects(tempObject.getBoundsX()) || getBoundsY().intersects(tempObject.getBoundsY()))) {
                if (zomID != tempObject.getZomID()) {
                    switch (random.nextInt(8)) {
                        case (0):
                            velY = -acc;
                            velX = -acc;
                            break;
                        case (1):
                            velY = -acc;
                            velX = acc;
                            break;
                        case (2):
                            velY = acc;
                            velX = -acc;
                            break;
                        case (3):
                            velY = acc;
                            velX = acc;
                            break;
                        case (4):
                            velY = 0;
                            velX = -acc;
                            break;
                        case (5):
                            velY = 0;
                            velX = acc;
                            break;
                        case (6):
                            velY = -acc;
                            velX = 0;
                            break;
                        case (7):
                            velY = acc;
                            velX = 0;
                            break;
                    }
                    timer = 5;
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

    public Rectangle getBoundsX() {
        int bx = x + getVelX(), by = y, bw = size + getVelX() / 2, bh = size;
        return new Rectangle(bx, by, bw, bh);
    }

    public Rectangle getBoundsY() {
        int bx = x, by = y + getVelY(), bw = size, bh = size + getVelY() / 2;
        return new Rectangle(bx, by, bw, bh);
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }
}
