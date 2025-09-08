package com.mygdx.game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GDXSpacecraft {
    private SpriteBatch batch;
    private Texture spacecraftTexture;
    private int spacecraftX;
    private int spacecraftY;
    private int spacecraftDX;

    public GDXSpacecraft(SpriteBatch batch, int initialX, int initialY) {
        this.batch = batch;
        this.spacecraftTexture = new Texture("Spacecraft.png"); // picture assigned
        this.spacecraftX = initialX; // initial coordinates of spacecraft
        this.spacecraftY = initialY;
        this.spacecraftDX = 0;
    }

    public void render() {
        spacecraftX += spacecraftDX; //
        batch.draw(spacecraftTexture, spacecraftX, spacecraftY); // draws spacecraft texture updated position.
    }

    public void dispose() {
        spacecraftTexture.dispose();
    }

    public void moveLeft() {
        spacecraftDX = -10;
    }

    public void moveRight() {
        spacecraftDX = 10;
    }

    public int getX() {   //
        return spacecraftX;
    }

    public int getY() {
        return spacecraftY;
    }
}

