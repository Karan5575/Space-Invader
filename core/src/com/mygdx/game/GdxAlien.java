package com.mygdx.game; //

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle; // rectangular areas used for collision detection


public class GdxAlien { //represents alien in the game
    private Texture alienTexture;  // image representing an alien
    private Sound alienSound; // sound played when alien is killed
    private SpriteBatch batch;  // used to draw alien
    private int x, y;   // position of alien
    private boolean alive; //

    public GdxAlien(SpriteBatch batch, int x, int y) {  // constructor class
        this.batch = batch;
        this.x = x;
        this.y = y;
        this.alienTexture = new Texture("Alien.png"); // loads alien image
        this.alienSound = Gdx.audio.newSound(Gdx.files.internal("invaders.mp3")); // alien sound
        this.alive = true; // alien as alive

    }


    public void render() {
        if (alive) {
            batch.draw(alienTexture, x, y);  // draws alien texture at its current position.

        }
    }

    public boolean isAlive() {
        return alive;  // to determine alien is alive
    }

    public void kill() {
        this.alive = false;
        alienSound.play();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, alienTexture.getWidth(), alienTexture.getHeight());
    }

    public void dispose() {
        alienTexture.dispose();
        alienSound.dispose();
    }

    public boolean collidesWith(Missile missile) {
        return alive && missile.isActive() && getBounds().overlaps(missile.getBounds());
    }
}






