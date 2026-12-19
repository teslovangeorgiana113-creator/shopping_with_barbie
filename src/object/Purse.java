package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Purse extends SuperObject {
    public Purse(int purseNum) {
        this.id = purseNum;
        name = "Purse";
        type = "Accessories";
        value = 70;
        collision = false;
        try {
            if (purseNum == 0) {
                image = ImageIO.read(getClass().getResourceAsStream("/objects/purse1.png"));
            } else {
                image = ImageIO.read(getClass().getResourceAsStream("/objects/purse2.png"));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onCollect(Player player) {
        gp.playSE(1);
    }
}
