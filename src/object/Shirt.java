package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Shirt extends SuperObject {
    public Shirt(int shirtNum) {
        this.id = shirtNum;
        name = "Shirt";
        type = "Clothing";
        value = 30;
        collision = false;
        try {
            if(shirtNum == 0){
                image = ImageIO.read(getClass().getResourceAsStream("/objects/Tshirt.png"));
            }
            else{
                image = ImageIO.read(getClass().getResourceAsStream("/objects/shirt1.png"));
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
