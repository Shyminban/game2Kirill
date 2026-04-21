package characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import static com.grupa2.game.Main.SCR_HEIGHT;

public class Bird {

    int x, y;
    int width, height;

    int speed;
    int jumpHeight;
    final int maxHeightOfJump = 100;
    boolean jump = true;
    int skin;
    int speed1;

    int frameCounter;
    Texture[] framesArray;

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        frameCounter = 0;
        updateskins();
        speed1 = speed;
    }

    private void updateskins() {
        framesArray = new Texture[]{
                new Texture("skins/bird"+ skin +"_0.png"),
                new Texture("skins/bird"+ skin +"_1.png"),
                new Texture("skins/bird"+ skin +"_2.png"),
                new Texture("skins/bird"+ skin +"_1.png"),
        };
    }

    public void restartSpeed() {
        speed = speed1;
    }


    public void setY(int y) {
        this.y = y;
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
        System.out.println(skin);
    }

    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            speed = speed1;
            y += (speed + 3);
            speed += 1;
        } else {
            y -= speed;
            speed += 1;
        }
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        return y <= SCR_HEIGHT;
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;
        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
        System.out.println(skin);
    }

    void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }


    public void setSkin(int skins) {
        skin = skins;
        updateskins();
    }
}