package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.grupa2.game.Main;
import components.MovingBackground;
import components.PrevSkin;
import components.TextButton;
import characters.Bird;

public class ScreenSkin implements Screen {
    Main myGdxGame;
    PrevSkin skinprev;
    MovingBackground background;
    TextButton buttonBuy, buttonR, buttonL;

    int skin;

    public ScreenSkin(Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        this.skinprev = new PrevSkin();
        buttonBuy = new TextButton(525, 90, "Select", 2);
        background = new MovingBackground("background/restart_bg.png");
        buttonR = new TextButton(770, 170, "->", 1);
        buttonL = new TextButton(50, 170, "<-", 1);
        this.skin = 0;

    }
    public int getSkin(){
        return this.skin;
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

            if (buttonR.isHit((int) touch.x, (int) touch.y)) {
                if (skin <= 2) {
                    skin += 1;
                }
            }
            if (buttonL.isHit((int) touch.x, (int) touch.y)) {
                if (skin != 0) {
                    skin -= 1;
                }
            }
            if (buttonBuy.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
                System.out.println(skin);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        skinprev.draw(myGdxGame.batch, skin);
        buttonBuy.draw(myGdxGame.batch);
        buttonR.draw(myGdxGame.batch);
        buttonL.draw(myGdxGame.batch);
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
        myGdxGame.dispose();
        background.dispose();
        skinprev.dispose();
        buttonBuy.dispose();
        buttonR.dispose();
        buttonL.dispose();
    }
}
