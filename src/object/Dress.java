package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Dress extends SuperObject{
    public Dress(int dressNum) {
        this.id = dressNum;
        name = "Dress";
        type = "Clothing";
        value = 30;
        collision = false;
        try {
            if(dressNum == 0){
                image = ImageIO.read(getClass().getResourceAsStream("/objects/dress1.png"));
            }
            else if(dressNum == 1){
                image = ImageIO.read(getClass().getResourceAsStream("/objects/dress2.png"));
            }
            else{
                image = ImageIO.read(getClass().getResourceAsStream("/objects/dress3.png"));
            }
        } catch(IOException e)

        {
            e.printStackTrace();
        }
    }

    @Override
    public void onCollect(Player player){
        gp.playSE(1);
    }
}
