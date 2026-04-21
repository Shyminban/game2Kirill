package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.grupa2.game.Main;
import components.MovingBackground;
import components.PointCounter;
import components.TextButton;

import static com.grupa2.game.Main.SCR_HEIGHT;
import static com.grupa2.game.Main.SCR_WIDTH;


public class ScreenRestart implements Screen {
    Main myGdxGame;
    MovingBackground background;
    TextButton buttonRestart, buttonMenu;
    PointCounter pointCounter;
    static int point;


    public ScreenRestart(Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        buttonRestart = new TextButton(400, 400, "Restart", 1);
        buttonMenu = new TextButton(400, 200, "Menu", 1);
        background = new MovingBackground("background/restart_bg.png");
        final int pointCounterMarginTop = 60;
        final int pointCounterMarginRight = 400;
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
    }

    @Override
    public void show() {

    }
    public static void getPoints(int points){
        point = points;
    }

    @Override
    public void render(float v) {

        if (Gdx.input.justTouched()) {

            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, point);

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
        buttonRestart.dispose();
        buttonMenu.dispose();
    }
}