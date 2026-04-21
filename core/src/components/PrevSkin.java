package components;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.grupa2.game.Main;

public class PrevSkin {
    Texture texture;
    Main myGdxGame;

    public PrevSkin() {
    }
    public Texture prevSkin(int skin){
        if (skin == 0) {
            texture = new Texture("skins/bird0_0.png");
        }else if (skin == 1) {
            texture = new Texture("skins/bird1_0.png");
        }else{
            texture = new Texture("skins/bird2_0.png");
        }
        return this.texture;
    }
    public void draw(Batch batch,int skin){
        batch.draw(prevSkin(skin), 450, 320);
    }
    public void dispose() {
        this.texture.dispose();
    }

}
