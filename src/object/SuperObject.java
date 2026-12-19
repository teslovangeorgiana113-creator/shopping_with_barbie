package object;

import entity.Player;
import interfaces.Collectible;
import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

//the parent class of all object classes
public abstract class SuperObject implements Collectible, Comparable<SuperObject> {
    public BufferedImage image;
    public String name;
    public int worldX, worldY;
    public Rectangle solidArea = new Rectangle(0,0,64,64);
    public int solidAreaDefaultX = 0;
    public int solidAreaDefaultY = 0;


    public boolean collision = false;
    protected int value; //value (used for score / shop)
    public String type;
    protected int id;//logical identity of the object

    protected GamePanel gp;

    public void setGamePanel(GamePanel gp) {
        this.gp = gp;
    }


    //id getter
    public int getId() {
        return id;
    }

//drawing the object
public void draw(Graphics g2, GamePanel gp) {
    int screenX = worldX - gp.player.worldX + gp.player.screenx;
    int screenY = worldY - gp.player.worldY + gp.player.screeny;

    if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenx &&
            worldX - gp.tileSize < gp.player.worldX + gp.player.screenx &&
            worldY + gp.tileSize > gp.player.worldY - gp.player.screeny &&
            worldY - gp.tileSize < gp.player.worldY + gp.player.screeny) {
        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }
}
    //alphabetic order
    @Override
    public int compareTo(SuperObject other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public void onCollect(Player player) {

    }
}
