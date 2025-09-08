package com.mygdx.game;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont; // used to draw text on screen essential for displaying scores and other text elements in game
import com.badlogic.gdx.graphics.g2d.SpriteBatch; // is used to draw 2d images
import com.badlogic.gdx.utils.ScreenUtils; // manages screen image rendering
import com.badlogic.gdx.Gdx; // for file io to get the score and points
import com.badlogic.gdx.Input; // input from key bindings
import java.util.ArrayList; // list to redeploy everything missile firing aliens etc
import java.util.Iterator; // checks for collisions between missiles
import java.util.Random; //


public class MyGdxGame extends ApplicationAdapter {
	SpriteBatch batch;

	private Texture Universe;
	private Texture space; // background
	private Sound spacecraftsound;       // sound for missile firing
	private int spacecraftX;    // spacecraft x and y coordinates
	private int spacecraftY;
	private float spacecraftSpeed;  // spacecraft speed
	private ArrayList<Texture> stars;  // stores multiple stars
	private int showStars;            // stars rendering
	private ArrayList<Missile> missiles;   // stores multiple missiles
	private int score;    // player's score
	private BitmapFont font;     // font for drawing text on the screen
	private ArrayList<GdxAlien> aliens;    // list for storing multiple aliens

	public void create() {
		batch = new SpriteBatch();

		Universe = new Texture("space bg1.jpg");
		space = new Texture("bg12.png");    // pictures
		spacecraftsound = Gdx.audio.newSound(Gdx.files.internal("explosion.mp3"));
		spacecraftX = 550;            // position of spacecraft
		spacecraftY = 30;         // position on Y axis
		spacecraftSpeed = 300;  // Pixels per second for speed
		stars = new ArrayList<>();
		showStars = 200;
		missiles = new ArrayList<>();
		score = 0;
		font = new BitmapFont();
		aliens = new ArrayList<>(); // list to begin from for aliens

		Random rand = new Random();
		for (int i = 0; i < 20; i++) {
			Texture star = new Texture("bg12.png");  // space background
			stars.add(star);
		}

		// number of aliens present on the screen and their position
		for (int i = 0; i < 10; i++) {
			aliens.add(new GdxAlien(batch, 40 + i * 120, 400));
			aliens.add(new GdxAlien(batch, 40 + i * 120, 300));
			aliens.add(new GdxAlien(batch, 40 + i * 120, 200));

		}
	}

	@Override
	public void render() {
		float delta = Gdx.graphics.getDeltaTime(); // time passed before the last frame
		ScreenUtils.clear(3, 0, 0, 1);
		handleInput(delta);   // users input
		updateMissiles(delta);  // updates the position of missiles and checks for collisions

		batch.begin();
		batch.draw(Universe, 0, 100); // cover background whole for universe
		batch.draw(Universe, 0, 0);

		batch.draw(space, spacecraftX, spacecraftY);

		if (showStars % 60 == 0) {
			for (Texture star : stars) {
				batch.draw(star, spacecraftX, spacecraftY);
			}
			showStars++;
		}

		for (Missile missile : missiles) {
			missile.render(batch); // renders missile
		}

		for (GdxAlien alien : aliens) {
			alien.render();
		}

		font.draw(batch, "Score: " + score, 10, Gdx.graphics.getHeight() - 10); // draws the score at this position
		batch.end();
	}

	private void handleInput(float delta) { // handles input from the user for moving spacecraft and missile firing
		if (Gdx.input.isKeyPressed(Input.Keys.A)) { // input for left movement
			spacecraftX -= spacecraftSpeed * delta;
			if (spacecraftX < 0) {
				spacecraftX = 0;
			}
		}
		if (Gdx.input.isKeyPressed(Input.Keys.D)) {  // moves the spacecraft right
			spacecraftX += spacecraftSpeed * delta;
			int screenWidth = Gdx.graphics.getWidth();
			int spacecraftWidth = space.getWidth();
			if (spacecraftX > screenWidth - spacecraftWidth) {   // to keep the spacecraft within the screen
				spacecraftX = screenWidth - spacecraftWidth;
			}
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) { // firing missile key
			fireMissile();
			spacecraftsound.play();  // Plays sound only when missile is fired using space key.
		}
	}

	private void fireMissile() {
		missiles.add(new Missile(spacecraftX + space.getWidth() / 2 - 5, spacecraftY + space.getHeight()));
	}

	private void updateMissiles(float delta) { // updates the missile so it can be fired again from the same position
		Iterator<Missile> missileIter = missiles.iterator(); // creates an iterator to loop through teh missiles.
		while (missileIter.hasNext()) {  // loops through each missile
			Missile missile = missileIter.next(); // retrieves the next missile to go back and forth
			missile.update(delta);  // updates the missiles position
			if (!missile.isActive()) {   // checks if missile is active
				missileIter.remove(); // remove inactive missile

				missile.dispose();
				continue;
			}

			// collision detection between missile and alien
			Iterator<GdxAlien> alienIter = aliens.iterator(); // creates an iterator to loop through the aliens
			while (alienIter.hasNext()) { // loops through each alien
				GdxAlien alien = alienIter.next(); // retrieves the next alien
				if (alien.isAlive() && alien.collidesWith(missile)) { // checks if teh alien is alive and collides with missile
					score += 100; // increments the score
					missileIter.remove(); // removes missile from list
					missile.dispose();
					alien.kill(); // alien killed plays sound
					break;   // breaks the loop
				}
			}
		}
	}

	@Override
	public void dispose() {
		batch.dispose();  // disposes sprite batch
		space.dispose(); // disposes space texture
		Universe.dispose(); // disposes the universe texture
		spacecraftsound.dispose();
		for (Texture star : stars) { // loops through each star texture
			star.dispose();
		}
		for (GdxAlien alien : aliens) { // loops through each alien
			alien.dispose(); // disposes of aliens resources
		}
		for (Missile missile : missiles) { // loops through each missiles
			missile.dispose(); // disposes of the missiles resources
		}
		font.dispose(); // disposes of the font
	}
}





