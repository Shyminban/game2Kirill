package com.grupa2.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import screens.ScreenGame;
import screens.ScreenMenu;
import screens.ScreenRestart;
import screens.ScreenSkin;

public class Main extends Game {
	public SpriteBatch batch;
	public ScreenRestart screenRestart;
	public ScreenGame screenGame;
	public ScreenMenu screenMenu;
	public ScreenSkin screenSkin;
	Texture birdTexture;
	public OrthographicCamera camera;
	public static final int SCR_WIDTH = 1280;
	public static final int SCR_HEIGHT = 720;

    @Override
	public void create () {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

		screenMenu = new ScreenMenu(this);
		screenSkin = new ScreenSkin(this);
		screenGame = new ScreenGame(this);
		screenRestart = new ScreenRestart(this);
		setScreen(screenMenu);
	}

	@Override
	public void dispose () {
		batch.dispose();
		birdTexture.dispose();
	}
}
