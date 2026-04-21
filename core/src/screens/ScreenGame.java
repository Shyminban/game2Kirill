package screens;

import characters.Bird;
import characters.Tube;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.grupa2.game.Main;
import components.MovingBackground;
import components.PointCounter;

import static com.grupa2.game.Main.SCR_WIDTH;
import static com.grupa2.game.Main.SCR_HEIGHT;

public class ScreenGame implements Screen {

    Main myGdxGame;
    Bird bird;
    PointCounter pointCounter;
    MovingBackground background;
    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;
    int tubeCount = 3;
    int gamePoints;
    Tube[] tubes;
    boolean isGameOver;

    public ScreenGame(Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        this.bird = new Bird(20, SCR_HEIGHT / 2, 6, 270, 230);
        background = new MovingBackground("background/game_bg.png");
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
        initTubes();
    }



    @Override
    public void show() {
        isGameOver = false;
        gamePoints = 0;
        bird.setY(SCR_HEIGHT / 2);
        bird.setSkin(myGdxGame.screenSkin.skin);
        initTubes();
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.isTouched()){
            bird.onClick();
        }

        bird.fly();
        background.move();
        if (!bird.isInField()) {
            System.out.println("not in field");
            isGameOver = true;
        }
        for (Tube tube : tubes) {
            tube.move();
            if (tube.isHit(bird)) {
                System.out.println("hit");
                isGameOver = true;

            } else if (tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();
            }
        }
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        if (isGameOver) {
            myGdxGame.setScreen(myGdxGame.screenRestart);
            ScreenRestart.getPoints(gamePoints);
            bird.restartSpeed();
        }

        background.draw(myGdxGame.batch);


        bird.draw(myGdxGame.batch);
        for (Tube tube : tubes) tube.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);

        myGdxGame.batch.end();
    }
    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }


    @Override
    public void resize(int width, int height) {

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
    }
}