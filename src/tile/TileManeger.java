package tile;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;

public class TileManeger {
    GamePanel gp;
    public Tile[] tile;
    public int[][] mapTileNum;

    public TileManeger(GamePanel gp) {
        this.gp = gp;
        tile = new Tile[40];
        mapTileNum = new int [gp.maxWorldCol][gp.maxWorldRow];
        loadMap("/maps/map1.txt");
        getTileImage();
    }

    public void getTileImage(){
        try{
            //floor
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/floor1.png")));
            tile[1] = new Tile();
            tile[1].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/floor2.png")));
            //wall
            tile[2] = new Tile();
            tile[2].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/wall_up.png")));
            tile[2].setCollision(true);
            tile[3] = new Tile();
            tile[3].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/wall_down.png")));
            tile[3].setCollision(true);
            tile[33] = new Tile();
            tile[33].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/wall_left.png")));
            tile[33].setCollision(true);
            tile[34] = new Tile();
            tile[34].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/wall_right.png")));
            tile[34].setCollision(true);
            //furniture
            //plant
            tile[4] = new Tile();
            tile[4].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/plant1.png")));
            tile[4].setCollision(true);
            tile[31] = new Tile();
            tile[31].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/plant2.png")));
            tile[31].setCollision(true);
            tile[32] = new Tile();
            tile[32].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/plant3.png")));
            tile[32].setCollision(true);
            //chairs and couch
            tile[5] = new Tile();
            tile[5].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/chair1.png")));
            tile[5].setCollision(true);
            tile[6] = new Tile();
            tile[6].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/chair2.png")));
            tile[6].setCollision(true);
            tile[7] = new Tile();
            tile[7].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/couch1.png")));
            tile[7].setCollision(true);
            tile[8] = new Tile();
            tile[8].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/couch2.png")));
            tile[8].setCollision(true);
            //closets and shelves
            //clothes
            tile[9] = new Tile();
            tile[9].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/clothes11.png")));
            tile[9].setCollision(true);
            tile[10] = new Tile();
            tile[10].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/clothes12.png")));
            tile[10].setCollision(true);
            tile[11] = new Tile();
            tile[11].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/clothes13.png")));
            tile[11].setCollision(true);
            tile[12] = new Tile();
            tile[12].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/clothes21.png")));
            tile[12].setCollision(true);
            tile[13] = new Tile();
            tile[13].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/clothes22.png")));
            tile[13].setCollision(true);
            tile[14] = new Tile();
            tile[14].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/clothes23.png")));
            tile[14].setCollision(true);
            //creams and perfumes
            tile[15] = new Tile();
            tile[15].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/creams11.png")));
            tile[15].setCollision(true);
            tile[16] = new Tile();
            tile[16].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/creams12.png")));
            tile[16].setCollision(true);
            tile[17] = new Tile();
            tile[17].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/creams13.png")));
            tile[17].setCollision(true);
            tile[18] = new Tile();
            tile[18].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/creams21.png")));
            tile[18].setCollision(true);
            tile[19] = new Tile();
            tile[19].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/creams22.png")));
            tile[19].setCollision(true);
            tile[20] = new Tile();
            tile[20].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/creams23.png")));
            tile[20].setCollision(true);
            //empty shelf
            tile[21] = new Tile();
            tile[21].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/emtyShelf1.png")));
            tile[21].setCollision(true);
            tile[22] = new Tile();
            tile[22].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/emptyShelf2.png")));
            tile[22].setCollision(true);
            //empty closet
            tile[23] = new Tile();
            tile[23].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/emptyCloset11.png")));
            tile[23].setCollision(true);
            tile[24] = new Tile();
            tile[24].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/emptyCloset12.png")));
            tile[24].setCollision(true);
            tile[25] = new Tile();
            tile[25].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/emptyCloset21.png")));
            tile[25].setCollision(true);
            tile[26] = new Tile();
            tile[26].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/emptyCloset22.png")));
            tile[26].setCollision(true);
            //cute_decor
            tile[27] = new Tile();
            tile[27].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/cute_decor.png")));
            tile[27].setCollision(true);
            //mirror
            tile[28] = new Tile();
            tile[28].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/mirror.png")));
            tile[28].setCollision(true);
            //cash register
            tile[29] = new Tile();
            tile[29].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/cash_register1.png")));
            tile[29].setCollision(true);
            tile[30] = new Tile();
            tile[30].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/background/cash_register2.png")));
            tile[30].setCollision(true);
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath){
        try {
            //we want to import the text file
            InputStream is = getClass().getResourceAsStream(filePath);
            //we want to read the actual content of the file
            BufferedReader br = new BufferedReader (new InputStreamReader(is));

            //we will read the text file inside the loop
            int col = 0;
            int row = 0;

            while(col < gp.maxWorldCol && row < gp.maxWorldRow){
                //it reads a single line and puts it inside the string
                String line  = br.readLine();
                //after reading the line, we will split the string when finding a space
                //placing the numbers in an array
                while(col < gp.maxWorldCol){
                    String numbers[] = line.split(" ");

                    int num = Integer.parseInt(numbers[col]);
                    //we store the extracted number in the mapTileNum[][]
                    mapTileNum[col][row]=num;
                    col++;
                }
                if(col == gp.maxWorldCol){
                    col = 0;
                    row ++;
                }

            }
            br.close();
        }catch(Exception e){

        }
    }

    //we are going to use "camera function"
    public void drawTile(Graphics2D g2){
       int worldCol = 0;
       int worldRow = 0;

       while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow){

           //extracting a tile number which is stored in mapTileNum[col][row]
           int tileNum = mapTileNum[worldCol][worldRow];

           //we want to find the coordinates
           //the actual position on the map
           int worldX = worldCol * gp.tileSize;
           int worldY = worldRow * gp.tileSize;
           //where do we want to draw on the screen?
           int screenX = worldX - gp.player.worldX + gp.player.screenx;
           int screenY = worldY - gp.player.worldY + gp.player.screeny;

           //we do not want to draw all if the tiles, only the ones we can actually see
           if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenx &&
                   worldX - gp.tileSize < gp.player.worldX + gp.player.screenx &&
                   worldY + gp.tileSize > gp.player.worldY - gp.player.screeny &&
                   worldY - gp.tileSize < gp.player.worldY + gp.player.screeny) {
               g2.drawImage(tile[tileNum].image,screenX,screenY,gp.tileSize,gp.tileSize,null);
           }

           worldCol ++;

           if(worldCol == gp.maxWorldCol){
               worldCol = 0;
               worldRow ++;
           }
       }
    }
}
