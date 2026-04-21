package com.grupa2.game;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.grupa2.game.Main;


// Please note that on macOS your application needs to be started with the -XstartOnFirstThread JVM argument
public class DesktopLauncher {
	public static void main (String[] arg) {
		Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
		config.setWindowedMode(Main.SCR_WIDTH, Main.SCR_HEIGHT);
		config.setForegroundFPS(60);
		config.setTitle("grupa2");
		new Lwjgl3Application(new Main(), config);
	}
}
