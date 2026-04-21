package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.grupa2.game.Main;
import components.MovingBackground;
import components.TextButton;

public class ScreenMenu implements Screen {
    Main myGdxGame;
    MovingBackground background;
    TextButton startButton, skinButton, exitButton;

    public ScreenMenu (Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        startButton = new TextButton(400, 500, "Start", 1);
        skinButton = new TextButton(400, 300, "Skin", 1);
        exitButton = new TextButton(400, 100, "Exit", 1);
        background = new MovingBackground("background/restart_bg.png");
    }
    @Override
    public void show() {
    }

    @Override
    public void render(float v) {

        if (Gdx.input.justTouched()) {

            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (startButton.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (skinButton.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenSkin);
            }
            if (exitButton.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        startButton.draw(myGdxGame.batch);
        skinButton.draw(myGdxGame.batch);
        exitButton.draw(myGdxGame.batch);

        myGdxGame.batch.end();

    }

    @Override
    public void resize(int i, int i1) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        startButton.dispose();
        skinButton.dispose();
        exitButton.dispose();
    }
}
