package main;

import object.*;

public class AssertSetter {
    GamePanel gp;

    public AssertSetter(GamePanel gp) {
        this.gp = gp;
    }

    //setting default objects and placing them on the map
    public void setObject() {

        SuperObject shirt1 = new Shirt(0);
        shirt1.worldX = 25 * gp.tileSize;
        shirt1.worldY = 25 * gp.tileSize;
        shirt1.setGamePanel(gp);
        gp.objM.addObject(shirt1);

        SuperObject shirt2 = new Shirt(1);
        shirt2.worldX = 8 * gp.tileSize;
        shirt2.worldY = 20 * gp.tileSize;
        shirt2.setGamePanel(gp);
        gp.objM.addObject(shirt2);

        SuperObject dress1 = new Dress(0);
        dress1.worldX = 17 * gp.tileSize;
        dress1.worldY = 17 * gp.tileSize;
        dress1.setGamePanel(gp);
        gp.objM.addObject(dress1);

        SuperObject dress2 = new Dress(1);
        dress2.worldX = 26 * gp.tileSize;
        dress2.worldY = 30 * gp.tileSize;
        dress2.setGamePanel(gp);
        gp.objM.addObject(dress2);

        SuperObject dress3 = new Dress(2);
        dress3.worldX = 10 * gp.tileSize;
        dress3.worldY = 40 * gp.tileSize;
        dress3.setGamePanel(gp);
        gp.objM.addObject(dress3);

        SuperObject shoes1 = new Shoes(0);
        shoes1.worldX = 2 * gp.tileSize;
        shoes1.worldY = 10 * gp.tileSize;
        shoes1.setGamePanel(gp);
        gp.objM.addObject(shoes1);

        SuperObject shoes2 = new Shoes(1);
        shoes2.worldX = 17 * gp.tileSize;
        shoes2.worldY = 21 * gp.tileSize;
        shoes2.setGamePanel(gp);
        gp.objM.addObject(shoes2);

        SuperObject shoes3 = new Shoes(2);
        shoes3.worldX = 48 * gp.tileSize;
        shoes3.worldY = 10 * gp.tileSize;
        shoes3.setGamePanel(gp);
        gp.objM.addObject(shoes3);

        SuperObject purse1 = new Purse(0);
        purse1.worldX = 34 * gp.tileSize;
        purse1.worldY = 35 * gp.tileSize;
        purse1.setGamePanel(gp);
        gp.objM.addObject(purse1);

        SuperObject purse2 = new Purse(0);
        purse2.worldX = 45 * gp.tileSize;
        purse2.worldY = 45 * gp.tileSize;
        purse2.setGamePanel(gp);
        gp.objM.addObject(purse2);

        SuperObject purse3 = new Purse(1);
        purse3.worldX = 15 * gp.tileSize;
        purse3.worldY = 5 * gp.tileSize;
        purse3.setGamePanel(gp);
        gp.objM.addObject(purse3);

        SuperObject makeup1 = new Makeup(0);
        makeup1.worldX = 41 * gp.tileSize;
        makeup1.worldY = 21 * gp.tileSize;
        makeup1.setGamePanel(gp);
        gp.objM.addObject(makeup1);

        SuperObject makeup2 = new Makeup(1);
        makeup2.worldX = 35 * gp.tileSize;
        makeup2.worldY = 30 * gp.tileSize;
        makeup2.setGamePanel(gp);
        gp.objM.addObject(makeup2);

        SuperObject makeup3 = new Makeup(2);
        makeup3.worldX = 10 * gp.tileSize;
        makeup3.worldY = 47 * gp.tileSize;
        makeup3.setGamePanel(gp);
        gp.objM.addObject(makeup3);

        SuperObject makeup4 = new Makeup(1);
        makeup4.worldX = 2 * gp.tileSize;
        makeup4.worldY = 25 * gp.tileSize;
        makeup4.setGamePanel(gp);
        gp.objM.addObject(makeup4);

        SuperObject perfume2 = new Perfume(1);
        perfume2.worldX = 9 * gp.tileSize;
        perfume2.worldY = 10 * gp.tileSize;
        perfume2.setGamePanel(gp);
        gp.objM.addObject(perfume2);

        SuperObject perfume1 = new Perfume(0);
        perfume1.worldX = 45 * gp.tileSize;
        perfume1.worldY = 40 * gp.tileSize;
        perfume1.setGamePanel(gp);
        gp.objM.addObject(perfume1);

        SuperObject perfume3 = new Perfume(2);
        perfume3.worldX = 15 * gp.tileSize;
        perfume3.worldY = 46 * gp.tileSize;
        perfume3.setGamePanel(gp);
        gp.objM.addObject(perfume3);

        SuperObject perfume4 = new Perfume(3);
        perfume4.worldX = 3 * gp.tileSize;
        perfume4.worldY = 21 * gp.tileSize;
        perfume4.setGamePanel(gp);
        gp.objM.addObject(perfume4);
    }
}
