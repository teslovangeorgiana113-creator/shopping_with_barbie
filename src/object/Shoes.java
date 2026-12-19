package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Shoes extends SuperObject {
    public Shoes(int numShoes) {
        this.id = numShoes;
        name = "Shoes";
        type = "Footwear";
        value = 20;
        collision = false;
        try {
            if(numShoes==0) {
                image = ImageIO.read(getClass().getResourceAsStream("/objects/shoes1.png"));
            }
            else if(numShoes==1) {
                image = ImageIO.read(getClass().getResourceAsStream("/objects/shoes2.png"));
            }
            else{
                image = ImageIO.read(getClass().getResourceAsStream("/objects/shoes3.png"));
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
