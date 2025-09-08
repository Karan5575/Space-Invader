package com.mygdx.game;

import com.badlogic.gdx.Gdx; //
import com.badlogic.gdx.graphics.Texture; // handles images of missiles
import com.badlogic.gdx.graphics.g2d.SpriteBatch;  // used to draw 2d textures
import com.badlogic.gdx.math.Rectangle; // for collision detection in a rectangular area

public class Missile {
    private static final float SPEED = 400; // missile movement speed
    private static final int WIDTH = 30;
    private static final int HEIGHT = 40;
    private float x;
    private float y;  // position of the missile
    private Texture texture; // image reperesenting the missile
    private boolean active;  // active missile

    public Missile(float x, float y) {
        this.x = x;
        this.y = y;
        this.texture = new Texture("rocket.png"); // loads the missile image
        this.active = true; // to set the missile to active
    }

    public void update(float delta) {
        y += SPEED * delta; // make the missile move on y axis
        if (y > Gdx.graphics.getHeight()) { // if missile ggoes off screen without hitting anything its deactivated
            active = false;
        }
    }

    public void render(SpriteBatch batch) { //
        if (active) {
            batch.draw(texture, x, y, WIDTH, HEIGHT);
        }
    }

    public boolean isActive() {
        return active;  // missile is active / true
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT); // bounds around it
    }

    public void dispose() {
        texture.dispose(); // disposes after goes out of screen
    }

    public float getX() {
        return x;
    }                          // returns the missile to x and y
                              // positions predetermined

    public float getY() {
        return y;  // r
    }
}

