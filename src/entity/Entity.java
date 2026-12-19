package entity;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Entity {
    public int worldX, worldY;
    public int speed;

    //describing an image with an accessible buffer of image data
    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public String direction;

    public int spriteCounter = 0;
    public int spriteNum = 1;

    //we want to set the solid area for our characters
    public Rectangle solidArea;
    public int solidAreaDefaultX,  solidAreaDefaultY;
    public boolean collisionOn = false;

    public abstract void update();
    public abstract void draw(Graphics2D g2d);
}
