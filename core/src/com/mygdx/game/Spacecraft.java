package com.mygdx.game;



public class Spacecraft {
    private int x;
    private int id;

    public Spacecraft(int id, int initialX) {
        this.id = id;
        this.x = initialX;
    }

    public void moveLeft() {  // moves spacecraft to left
        x -= 10;
    }

    public void moveRight() {  //   moves spacecraft to the right
        x += 10;
    }

    public int getX() {
        return x;
    }
}
