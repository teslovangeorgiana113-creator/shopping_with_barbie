package main;
import entity.Player;
import object.InventoryUpgrade;
import object.ObjectManager;
import object.SuperObject;
import tile.TileManeger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {

    //screen settings
    final int originalTileSize = 32; //16x16 tile (standard)
    //we will scale the size of the tile
    final int scale = 2;
    public int tileSize = originalTileSize * scale;//64x64 tile
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol; //64 * 16 pixels
    public final int screenHeight = tileSize * maxScreenRow; //64 * 12

    //world  settings
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;

    //in order to simulate time during the execution of the program
    //A thread = something you can start and stop => once it started, it keeps the program running until you stop it

    TileManeger tileM = new TileManeger(this);
    KeyHandler keyH = new KeyHandler();
    Sound sound = new Sound();
    //setting the frames per second (fps)
    int fps = 60;

    public CollisionChecker cC = new CollisionChecker(this);
    public AssertSetter aS = new AssertSetter(this);
    Thread gameThread;

    //entity and object
    public Player player = new Player(this, keyH);
    public ObjectManager objM = new ObjectManager(this);
    //we will instantiate objects and place them on the map

    //game state
    public enum GameState {PLAY, INVENTORY, INSTRUCTIONS, WIN, LOSE}

    public GameState gameState = GameState.INSTRUCTIONS;

    //game timer
    private int timeLeft = 120;//120 seconds = 2 minutes
    private int frameCounter = 0;//60 frames = 1 second

    //close button
    private final Rectangle closeButton = new Rectangle(screenWidth - 60, 20, 40, 40);

    //inventory upgrade
    public boolean inventoryUpgradeSpawned = false;

    //WIN warning message
    private String winWarningMessage = null;
    private static final int WIN_WORNING_DURATION = 180;
    private int winWarningTimer = 0;

    private boolean playedLose = false;
    private boolean playedWin = false;

    //constructor
    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        Color color = new Color(223, 172, 146);
        this.setBackground(color);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        //for our closeButton to work, we need to add a MouseListener
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleMouseClick(e.getPoint());
            }
        });
        this.setFocusable(true);
        this.requestFocus();
    }

    public void setupGame() {
        //objects
        aS.setObject();
        //sounds
        playMusic(0);
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void run() {

        double drawInterval = (double) 1000000000 / fps;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {

            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if (timer >= 1000000000) {
                System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update() {

        if (gameState == GameState.INSTRUCTIONS && keyH.startPressed) {
            gameState = GameState.PLAY;
            keyH.startPressed = false;
        }

        if ((gameState == GameState.WIN || gameState == GameState.LOSE) && keyH.startPressed) {
            restartGame();
        }

        if (gameState == GameState.PLAY) {
            frameCounter++;

            if (frameCounter >= 60) {
                timeLeft--;
                frameCounter = 0;

                if (timeLeft <= 0) {
                    enterLoseState();
                    System.out.println("TIME'S UP! YOU LOST!");
                }
            }

            if (winWarningTimer > 0) {
                winWarningTimer--;
                if (winWarningTimer == 0) {
                    winWarningMessage = null;
                }
            }

            player.update();
            objM.applyRemovals();
        }
    }

    //it's like my paintbrush
    public void paintComponent(Graphics g) {
        //we always have to include this method
        super.paintComponent(g);
        //we change the graphics in 2D
        Graphics2D g2d = (Graphics2D) g;
        //TILES
        tileM.drawTile(g2d);
        //OBJECT (we draw all not null objects)
        //we will use a copy, since we modify the original list at the same time
        for (SuperObject obj : new ArrayList<>(objM.getObjects())) {
            obj.draw(g2d, this);
        }
        //PLAYER
        player.draw(g2d);

        //TIMER
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRoundRect(10, 15, 130, 35, 20, 20);
        g2d.setColor(Color.pink);
        g2d.drawString("Time: " + timeLeft, 20, 40);


        //INVENTORY
        if (gameState == GameState.INVENTORY) {
            drawInventory(g2d);
        }

        //WIN
        if (gameState == GameState.WIN) {
            drawWinScreen(g2d);
        }

        //LOSE
        if (gameState == GameState.LOSE) {
            drawLoseScreen(g2d);
        }

        //INSTRUCTIONS
        if (gameState == GameState.INSTRUCTIONS) {
            drawInstructions(g2d);
        }

        //UPGRADE INVENTORY
        if (gameState == GameState.PLAY && player.isInventoryFullWarning()) {
            drawFullInventory(g2d);
        }

        //WIN WARNING
        if (winWarningMessage != null) {
            drawWinWarning(g2d);
        }

        g2d.dispose();
    }

    //restart game
    public void restartGame() {
        player.resetPlayerState();

        timeLeft = 120;
        frameCounter = 0;

        objM.reset();
        aS.setObject();

        inventoryUpgradeSpawned = false;

        playedWin = false;
        playedLose = false;

        gameState = GameState.INSTRUCTIONS;
    }

    public void showWinWarning(String message) {
        winWarningMessage = message;
        winWarningTimer = WIN_WORNING_DURATION;
    }

    public void spawnInventoryUpgradeIfNeeded() {
        if (inventoryUpgradeSpawned) return;

        InventoryUpgrade upgrade = new InventoryUpgrade();
        upgrade.worldX = 23 * tileSize;
        upgrade.worldY = 20 * tileSize;
        upgrade.setGamePanel(this);

        objM.addObject(upgrade);
        inventoryUpgradeSpawned = true;
    }

    public void drawFullInventory(Graphics2D g2d) {
        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRoundRect(40, screenHeight - 100, screenWidth - 80, 50, 20, 20);

        g2d.setColor(Color.pink);
        g2d.drawString("Inventory is full! Find an upgrade", 60, screenHeight - 65);
    }

    public void drawInventory(Graphics2D g2d) {
        g2d.setColor(new Color(255, 0, 248, 180));
        g2d.fillRect(50, 50, screenWidth - 100, screenHeight - 100);

        g2d.setColor(Color.white);
        g2d.drawString("INVENTORY", 60, 80);

        int x = 60;
        int y = 120;

        for (SuperObject obj : player.getInventory()) {
            g2d.drawImage(obj.image, x, y, tileSize, tileSize, null);

            g2d.setColor(Color.white);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.drawString(obj.name, x + 10, y + tileSize);
            x += tileSize + 20;

            if (x > screenWidth - 100) {
                x = 60;
                y += tileSize + 40;
            }
        }

        drawCloseButton(g2d);
    }

    public void drawInstructions(Graphics2D g2d) {
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(50, 50, screenWidth - 100, screenHeight - 100);

        g2d.setColor(Color.white);
        g2d.setFont(new Font("Arial", Font.BOLD, 28));
        g2d.drawString("WELCOME TO THE GAME", 325, 100);

        g2d.setFont(new Font("Arial", Font.PLAIN, 18));
        int y = 160;

        g2d.drawString("Goal:", 100, y);
        y += 30;
        g2d.drawString("- Collect all required outfits", 120, y);
        y += 25;
        g2d.drawString("- Reach the cash register before time runs out", 120, y);

        y += 40;
        g2d.drawString("Controls:", 100, y);
        y += 30;
        g2d.drawString("- Move: W A S D keys", 120, y);
        y += 25;
        g2d.drawString("- Open Inventory: I", 120, y);

        y += 40;
        g2d.drawString("Warnings:", 100, y);
        y += 30;
        g2d.drawString("- Inventory has limited space", 120, y);
        y += 25;
        g2d.drawString("- Duplicate items cause penalties", 120, y);

        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Press ENTER to start", screenWidth - 300, screenHeight - 80);

        drawCloseButton(g2d);
    }

    public void drawWinWarning(Graphics2D g2d) {
        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRoundRect(40, screenHeight - 100, screenWidth - 80, 50, 20, 20);

        g2d.setColor(Color.pink);
        g2d.drawString(winWarningMessage, 60, screenHeight - 65);
    }

    public void drawWinScreen(Graphics2D g2d) {
        g2d.setColor(new Color(0, 150, 0, 200));
        g2d.fillRect(0, 0, screenWidth, screenHeight);

        g2d.setColor(Color.white);
        g2d.setFont(new Font("Arial", Font.BOLD, 44));
        g2d.drawString("YOU WON <3!", 330, 200);

        g2d.setFont(new Font("Arial", Font.PLAIN, 22));
        g2d.drawString("Great job! All itmes were collected.", 220, 280);
        g2d.drawString("Press ENTER to restart", 220, 400);

        drawCloseButton(g2d);

    }

    public void drawLoseScreen(Graphics2D g2d) {
        g2d.setColor(new Color(150, 0, 0, 200));
        g2d.fillRect(0, 0, screenWidth, screenHeight);

        g2d.setColor(Color.white);
        g2d.setFont(new Font("Arial", Font.BOLD, 44));
        g2d.drawString("YOU LOST </3!", 330, 200);

        g2d.setFont(new Font("Arial", Font.PLAIN, 22));
        g2d.drawString("Time is up", 220, 280);
        g2d.drawString("Press ENTER to try again", 220, 400);

        drawCloseButton(g2d);
    }

    public void drawCloseButton(Graphics2D g2d) {
        g2d.setColor(Color.red);
        g2d.fillRect(closeButton.x, closeButton.y, closeButton.width, closeButton.height);

        g2d.setColor(Color.white);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("X", closeButton.x + 12, closeButton.y + 28);
    }

    //clicking logic for the MouseListener
    public void handleMouseClick(Point p) {
        if (closeButton.contains(p)) {
            if (gameState == GameState.INSTRUCTIONS) {
                gameState = GameState.PLAY;
            } else if (gameState == GameState.INVENTORY) {
                gameState = GameState.PLAY;
            } else if (gameState == GameState.WIN || gameState == GameState.LOSE) {
                restartGame();
            }
        }
    }

    public void playMusic(int i) {
        sound.setFile(i);
        sound.play();
        sound.loop();
    }

    public void stopMusic() {
        sound.stop();
    }

    //for sound effects, we don't need to loop it
    public void playSE(int i) {
        sound.setFile(i);
        sound.play();
    }

    //WIN and LOSE music
    public void enterWinState(){
        stopMusic();
        playSE(6);
        playedWin =true;
        gameState = GameState.WIN;
}

public void enterLoseState(){
        stopMusic();
        playSE(7);
        playedLose =true;
        gameState = GameState.LOSE;
}

}
