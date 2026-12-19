package main;

import entity.Entity;
import object.SuperObject;

public class CollisionChecker {
    GamePanel gp;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    //we will use this method for every character collision (player, NPCs, etc.)
    public void checkTile(Entity entity) {
        //1. we want to know the worldX si worldY of the player's solidArea
        //there are 4 points to be checked (LeftX, RightX, TopY, BottomY)
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;

        //we will use them in order to find the column and row numbers
        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        //in order to check for collision, we only need two tiles
        int tileNum1, tileNum2;

        switch (entity.direction) {
            case "up":
                //we use this to find out what tile the player is trying to step onto
                entityTopRow = (entityTopWorldY - entity.speed) / gp.tileSize;
                //there are two possibilities
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                //cash register check
                checkCashRegister(tileNum1);
                checkCashRegister(tileNum2);
                if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                    entity.collisionOn = true;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                checkCashRegister(tileNum1);
                checkCashRegister(tileNum2);
                if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                    entity.collisionOn = true;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                checkCashRegister(tileNum1);
                checkCashRegister(tileNum2);
                if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                    entity.collisionOn = true;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                checkCashRegister(tileNum1);
                checkCashRegister(tileNum2);
                if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                    entity.collisionOn = true;
                }
                break;
        }
    }

    //we check if the player is hitting any object and if he is, we return the index of the object
    public SuperObject checkObject(Entity entity, boolean player) {
        SuperObject collidedObject = null;
        for (SuperObject obj : gp.objM.getObjects()) {
            //get entity's solid area position
            entity.solidArea.x = entity.worldX + entity.solidArea.x;
            entity.solidArea.y = entity.worldY + entity.solidArea.y;
            //get the object's solid area position
            obj.solidArea.x = obj.worldX + obj.solidArea.x;
            obj.solidArea.y = obj.worldY + obj.solidArea.y;

            switch (entity.direction) {
                case "up":
                    entity.solidArea.y -= entity.speed;
                    //intersects is a method taht automatically checks if the two rectangles are colliding or not
                    if (entity.solidArea.intersects(obj.solidArea)) {
                        if (obj.collision == true) {
                            entity.collisionOn = true;
                        }
                        if (player == true) {
                            collidedObject = obj;
                        }
                    }
                    break;
                case "down":
                    entity.solidArea.y += entity.speed;
                    if (entity.solidArea.intersects(obj.solidArea)) {
                        if (obj.collision == true) {
                            entity.collisionOn = true;
                        }
                        if (player == true) {
                            collidedObject = obj;
                        }
                    }
                    break;
                case "left":
                    entity.solidArea.x -= entity.speed;
                    if (entity.solidArea.intersects(obj.solidArea)) {
                        if (obj.collision == true) {
                            entity.collisionOn = true;
                        }
                        if (player == true) {
                            collidedObject = obj;
                        }
                    }
                    break;
                case "right":
                    entity.solidArea.x += entity.speed;
                    if (entity.solidArea.intersects(obj.solidArea)) {
                        if (obj.collision == true) {
                            entity.collisionOn = true;
                        }
                        if (player == true) {
                            collidedObject = obj;
                        }
                    }
                    break;
            }
            entity.solidArea.x = entity.solidAreaDefaultX;
            entity.solidArea.y = entity.solidAreaDefaultY;
            obj.solidArea.x = obj.solidAreaDefaultX;
            obj.solidArea.y = obj.solidAreaDefaultY;
        }
        return collidedObject;
    }

    public void checkCashRegister (int tileNum){
        if(tileNum == 29 || tileNum == 30){
            try{
                gp.player.finishGame();
                gp.enterWinState();
                System.out.println("YOU WON!");
            } catch (exceptions.GameNotFinishedException e){
                System.out.println(e.getMessage());
                gp.showWinWarning(e.getMessage());
            }
        }
    }
}
