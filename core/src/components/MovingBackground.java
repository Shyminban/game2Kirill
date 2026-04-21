package components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.grupa2.game.Main;

import static com.grupa2.game.Main.SCR_WIDTH;
import static com.grupa2.game.Main.SCR_HEIGHT;

public class MovingBackground {

    Texture texture;

    int texture1X, texture2X;
    int speed = 2;
    Main MyGdxGame;

    public MovingBackground(String pathToTexture) {
        texture1X = 0;
        texture2X = MyGdxGame.SCR_WIDTH;
        texture = new Texture(pathToTexture);
    }

    public void move() {
        texture1X -= speed;
        texture2X -= speed;

        if (texture1X <= -SCR_WIDTH) {
            texture1X = SCR_WIDTH;
        }
        if (texture2X <= -SCR_WIDTH) {
            texture2X = SCR_WIDTH;
        }
    }

    public void draw(Batch batch) {
        batch.draw(texture, texture1X, 0, SCR_WIDTH + 2, SCR_HEIGHT);
        batch.draw(texture, texture2X, 0, SCR_WIDTH + 2 , SCR_HEIGHT);
    }

    public void dispose() {
        texture.dispose();
    }

}