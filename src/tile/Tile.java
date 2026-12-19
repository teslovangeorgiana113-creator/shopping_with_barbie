package tile;

import interfaces.Collidable;

import java.awt.image.BufferedImage;

//a class that represents a single tile
public class Tile implements Collidable {
    public BufferedImage image;
    public boolean collision = false;

    @Override
    public void setCollision(boolean collision) {
        this.collision = collision;
    }

}
