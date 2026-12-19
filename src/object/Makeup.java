package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Makeup extends SuperObject {
    public Makeup(int makeupNum) {
        this.id = makeupNum;
        name = "Makeup";
        type = "Makeup & Skincare";
        value = 20;
        collision = false;
        try {
            if (makeupNum == 0) {
                image = ImageIO.read(getClass().getResourceAsStream("/objects/lipstick.png"));
            }
           else if (makeupNum == 1) {
                image = ImageIO.read(getClass().getResourceAsStream("/objects/makeup2.png"));
            }
           else {
               image = ImageIO.read(getClass().getResourceAsStream("/objects/makeup3.png"));
           }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onCollect(Player player){
        gp.playSE(2);
    }
}
