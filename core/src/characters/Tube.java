package characters;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

import static com.grupa2.game.Main.SCR_WIDTH;
import static com.grupa2.game.Main.SCR_HEIGHT;


public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;
    int distanceBetweenTubes;
    int x;
    int speed = 10;
    int width = 200;
    int height = 500;
    int gapHeight = 500;
    int gapY;
    boolean isPointReceived = false;
    Random random = new Random();

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + 100 + random.nextInt(SCR_HEIGHT - 2 * (100 + gapHeight / 2));
        }
    }

    public Tube(int tubeCount, int tubeIdx) {

        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;
        gapY = 500 / 2 + 100 + random.nextInt(SCR_HEIGHT - 2 * (100 + 500 / 2));
        textureUpperTube = new Texture("Tube/tube_flipped.png");
        textureDownTube = new Texture("Tube/tube.png");
    }
    public boolean isHit(Bird bird) {

        if (bird.y <= gapY - gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x){
            return true;
        }

        return bird.y + bird.height >= gapY + gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x;
    }
    public boolean needAddPoint(Bird bird) {
        return bird.x >= x + width && !isPointReceived;
    }
    public void setPointReceived() {
        isPointReceived = true;
    }
    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }

}