package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class InventoryUpgrade  extends SuperObject{

    public InventoryUpgrade(){
        name="Inventory Upgrade";
        type="Upgrade";
        value = 0;
        collision = false;

        try{
            image = ImageIO.read(getClass().getResourceAsStream("/objects/money_update.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void onCollect(Player player) {
        player.increaseInventorySize(10);
        player.clearInventoryFullWarning();
        gp.playSE(5);
        gp.objM.markForRemoval(this);
        System.out.println("Inventory upgraded");
    }
}
