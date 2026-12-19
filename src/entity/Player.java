package entity;
import exceptions.DuplicateItemException;
import exceptions.GameNotFinishedException;
import exceptions.InventoryFullException;
import main.GamePanel;
import main.KeyHandler;
import object.ObjectUtils;
import object.SuperObject;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.*;
import java.util.List;

public class Player  extends Entity {
    GamePanel gp;
    KeyHandler keyH;
    private boolean inventoryKeyHandled = false;
    private boolean inventoryFullWarning = false;
    private static final int MAX_INVENTORY_SIZE = 10;
    private int maxInventorySize = MAX_INVENTORY_SIZE;

    //they indicate where we draw the player on the screen
    public final int screenx;
    public final int screeny;

    private final List<SuperObject> inventory = new ArrayList<>();//where we keep collected items
    public List<SuperObject> getInventory() {
        return Collections.unmodifiableList(inventory);
    }
    private final Map<String, Integer> requiredItems  = Map.of(//the list of items we need to find
            "Dress",3,
            "Shoes",3,
            "Purse",2,
            "Shirt",2,
            "Makeup",3,
            "Perfume",4
    );

    //timer
    private int penaltyTimer = 0;
    private static final int PENALTY_DURATION = 180; //3 seconds at 60 FPS

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        screenx = gp.screenWidth / 2 - (gp.tileSize / 2);
        screeny = gp.screenHeight / 2 - (gp.tileSize / 2);

        solidArea = new Rectangle();//(x,y,width,height)
        solidArea.x=8;
        solidArea.y=16;
        //we record the default values, because they are going to be changed
        solidAreaDefaultX=solidArea.x;
        solidAreaDefaultY=solidArea.y;
        solidArea.width=48;
        solidArea.height=48;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues() {
        //starting position
        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "down";
    }

    public void resetPlayerState(){
        inventory.clear();
        maxInventorySize = MAX_INVENTORY_SIZE;

        inventoryKeyHandled = false;
        penaltyTimer = 0;
        inventoryFullWarning = false;

        setDefaultValues();
    }

    public void getPlayerImage(){
        try{
            //loading images
            up1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_up1.png")));
            up2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_up2.png")));
            down1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_down1.png")));
            down2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_down2.png")));
            left1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_left1.png")));
            left2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_left2.png")));
            right1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_right1.png")));
            right2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/player/girl_right2.png")));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    //we check our inventory so far
    private Map<String, Integer> getCollectedItems(){
        Map<String, Integer> collected = new HashMap<>();

        for(SuperObject obj : inventory){
            collected.put(obj.name,collected.getOrDefault(obj.name,0)+1);
        }
        return collected;
    }

    //duplicates checking
    private boolean hasSameItem(SuperObject obj) {
        for (SuperObject o : inventory){
            if(o.getClass() == obj.getClass() && o.getId() == obj.getId()){
                return true;
            }
        }
        return false;
    }

    //if we hit a duplicate object, we are pushed back
    private void pushBack(){
        int push = 20;

        switch(direction){
            case "up": worldY += push; break;
            case "down": worldY -= push; break;
            case "left": worldX += push; break;
            case "right": worldX -= push; break;
        }
    }

    //full inventory
    public boolean isInventoryFullWarning(){
        return inventoryFullWarning;
    }

    public void clearInventoryFullWarning(){
        inventoryFullWarning = false;
    }

    public void increaseInventorySize(int amount){
        maxInventorySize += amount;
    }

    //adding an item to inventory (collision with object => collisionChecker returns SuperObject => we collect it)
    //InventoryFullException
    //DuplicateItemException
    public void addToInventory(SuperObject obj)
    throws InventoryFullException, DuplicateItemException {
        if(inventory.size() == maxInventorySize){
            throw new InventoryFullException("Inventory is full! Cannot collect." + obj.name);
        }

        if(hasSameItem(obj)){
            throw new DuplicateItemException("Item already in inventory:" + obj.name);
        }

        inventory.add(obj);
    }

    //sorting all the items in Inventory
    public void sortInventory(){
        Collections.sort(inventory);
    }

    //GameNotFinished exception
    public void finishGame(){
        Map<String, Integer> collected = getCollectedItems();

        for(String name: requiredItems.keySet()){
            int needed = requiredItems.get(name);
            int have = collected.getOrDefault(name,0);

            if(have < needed){
                throw new GameNotFinishedException("Missing " + (needed-have) + " " + name);
            }
        }

        System.out.println("All required items have been collected!");
    }

    //it gets called 60 times => the image changes every 15 frames
    @Override
    public void update() {
        //INVENTORY TOGGLE (once per key pressed)
        if(keyH.inventoryPressed && !inventoryKeyHandled){
            if(gp.gameState == GamePanel.GameState.PLAY){
                gp.gameState = GamePanel.GameState.INVENTORY;
                sortInventory();
            } else if(gp.gameState == GamePanel.GameState.INVENTORY){
                gp.gameState = GamePanel.GameState.PLAY;
            }
            inventoryKeyHandled = true;
        }

        if(penaltyTimer > 0){
            penaltyTimer--;
            return;
        }

        if(!keyH.inventoryPressed){
            inventoryKeyHandled = false;
        }

        //the rest og the logic will only work if gameState==PLAY
        if(gp.gameState != GamePanel.GameState.PLAY) {
            return;
        }
        else {
            if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed) {
                if (keyH.upPressed) {
                    direction = "up";
                } else if (keyH.downPressed) {
                    direction = "down";
                } else if (keyH.leftPressed) {
                    direction = "left";
                } else {
                    direction = "right";
                }

                //check tile collision
                collisionOn = false;
                gp.cC.checkTile(this);

                //check object collision (we cannot collect if we don't have enough space)
                SuperObject obj = gp.cC.checkObject(this, true);
                if (obj != null) {
                    try {
                        obj.onCollect(gp.player);
                        addToInventory(obj);
                        gp.objM.markForRemoval(obj);

                        //use of generic class
                        int clothingCount = ObjectUtils.countByCategory(obj.type,inventory);
                        System.out.println(obj.name + " collected! You now have " + clothingCount + " " + obj.type + " items");

                    } catch(DuplicateItemException e){
                        System.out.println(e.getMessage());

                        penaltyTimer = PENALTY_DURATION;
                        pushBack();
                        gp.playSE(4);
                    }
                    catch(InventoryFullException e){
                            System.out.println(e.getMessage());
                            inventoryFullWarning = true;

                            //spawn inventory upgrade
                            gp.spawnInventoryUpgradeIfNeeded();
                            penaltyTimer = 60; //you DO NOT get a penalty if you run out of space, there are 60 FPS
                            pushBack();
                            gp.playSE(4);
                    }
                }

                //if collision == false => player can move only when the tiles aren't solid
                if (!collisionOn) {
                    switch (direction) {
                        case "up":
                            worldY -= speed;
                            break;
                        case "down":
                            worldY += speed;
                            break;
                        case "left":
                            worldX -= speed;
                            break;
                        case "right":
                            worldX += speed;
                            break;
                    }
                }

                spriteCounter++;
                if (spriteCounter > 12) {
                    if (spriteNum == 1) {
                        spriteNum = 2;
                    } else if (spriteNum == 2) {
                        spriteNum = 1;
                    }
                    spriteCounter = 0;
                }
            }
        }
    }


    @Override
    public void draw(Graphics2D g2d){
        //int playerSize = 2* gp.tileSize;

        BufferedImage image = null;

        switch(direction){
            case "up" :
                if(spriteNum == 1) {
                    image = up1;
                }
                if(spriteNum == 2) {
                    image = up2;
                }
                break;
            case "down" :
                if(spriteNum == 1) {
                    image = down1;
                }
                if(spriteNum == 2) {
                    image = down2;
                }
                break;
            case "left" :
                if(spriteNum == 1) {
                    image = left1;
                }
                if(spriteNum == 2) {
                    image = left2;
                }
                break;
             case "right" :
                if(spriteNum == 1) {
                    image = right1;
                }
                if(spriteNum == 2) {
                    image = right2;
                }
                break;
        }
        g2d.drawImage(image,screenx,screeny,gp.tileSize,gp.tileSize,null);
    }
}
