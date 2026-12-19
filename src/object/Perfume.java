package object;

import entity.Player;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Perfume extends SuperObject {
    public Perfume(int PerfumeNum) {
        this.id = PerfumeNum;
        name = "Perfume";
        type = "Fragrance";
        value = 100;
        collision = false;
        try {
            if(PerfumeNum == 0){
                image = ImageIO.read(getClass().getResourceAsStream("/objects/parfume1.png"));
            }
            else if(PerfumeNum == 1){
                image = ImageIO.read(getClass().getResourceAsStream("/objects/parfume2.png"));
            }
            else if(PerfumeNum == 2){
                image = ImageIO.read(getClass().getResourceAsStream("/objects/perfume3.png"));
            }
            else{
                image = ImageIO.read(getClass().getResourceAsStream("/objects/perfume4.png"));
            }
        } catch(IOException e)

        {
            e.printStackTrace();
        }
    }

    @Override
    public void onCollect(Player player){
        gp.playSE(3);
    }
}
