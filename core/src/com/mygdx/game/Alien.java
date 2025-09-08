package com.mygdx.game; // it declares that this class is part of my.gdx.game package

import com.badlogic.gdx.graphics.Texture; // handles images from libgdx
import com.badlogic.gdx.graphics.g2d.SpriteBatch;  // used to draw 2d textures
import com.badlogic.gdx.math.Rectangle; // represents rectangular areas used for collision detection

public class Alien {
    private Texture texture;
    private float x;
    private float y;
    private boolean active;

    public Alien(float x, float y) {
        this.x = x;
        this.y = y;
        this.texture = new Texture("Alien.png");
        this.active = true;
    }

    public void render(SpriteBatch batch) {
        if (active) {
            batch.draw(texture, x, y);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, texture.getWidth(), texture.getHeight());
    }
}


