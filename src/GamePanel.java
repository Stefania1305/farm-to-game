import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements KeyListener, MouseMotionListener, MouseListener {

    TimeOfDay timeOfDay = TimeOfDay.DAY;//initializing time of day
    boolean gameWon = false;
    int score = 0;
    JButton restartButton;
    int storeSpawnX = 5;
    int storeSpawnY = 5; // player spawns here
    int shopkeeperX = 5;//shopkeeper spawns above player
    int shopkeeperY = 2;
    int doorX = storeSpawnX;
    int doorY = storeSpawnY + 2; // door spawns below player
    int time = 0;
    int dayLength = 90;
    int currentDay = 1;

    int tileSize = 48;
    boolean shopOpen = false;
    GameState gameState = GameState.START;
    //creating farm
    Farm farm = new Farm(10,10);
    Farm storeMap = new Farm(10,10);
    //creating player
    Player player = new Player();
    //images
    Image grass, soil, seed, plant1, plant2, crop, playerSprite;
    Image tree, rock;
    Image store, door;
    Image shopkeeper;
    Image fenceH, fenceV;
    Image floorTile, wallTile;
    Image woodIcon, rockIcon;
    Image hoeIcon, seedIcon, waterIcon, axeIcon, pickaxeIcon, cropIcon;
    JButton playButton;
    int mouseX = 0;
    int mouseY = 0;
    ArrayList<ShopButton> shopButtons = new ArrayList<>();
    public GamePanel() {
        addMouseMotionListener(this);
        addMouseListener(this);
        playButton = new JButton("Play");
        playButton.setBounds(170, 400, 140, 40);

        playButton.addActionListener(e -> {
            gameState = GameState.FARM;//starts the game
            playButton.setVisible(false);
            requestFocusInWindow();
            repaint();
        });

        add(playButton);
        restartButton = new JButton("Restart");
        restartButton.setBounds(170, 300, 140, 40);
        restartButton.setVisible(false);
        restartButton.addActionListener(e -> restartGame());
        setLayout(null);
        add(restartButton);
        setPreferredSize(new Dimension(480,480));
        setFocusable(true);
        addKeyListener(this);
        loadImages();
        createStoreMap();
        Timer dayTimer = new Timer(750, e -> updateTime());
        dayTimer.start();
    }
    void loadImages(){
        grass = new ImageIcon("assets/grass.png").getImage();
        soil = new ImageIcon("assets/soil.png").getImage();
        seed = new ImageIcon("assets/seed.png").getImage();
        plant1 = new ImageIcon("assets/plant1.png").getImage();
        plant2 = new ImageIcon("assets/plant2.png").getImage();
        crop = new ImageIcon("assets/crop.png").getImage();
        door = new ImageIcon("assets/door.png").getImage();
        tree = new ImageIcon("assets/tree.png").getImage();
        rock = new ImageIcon("assets/rock.png").getImage();
        store = new ImageIcon("assets/store.png").getImage();
        shopkeeper = new ImageIcon("assets/shopkeeper.png").getImage();
        floorTile = new ImageIcon("assets/floor.png").getImage();
        wallTile = new ImageIcon("assets/wall.png").getImage();
        playerSprite = new ImageIcon("assets/player.png").getImage();
        woodIcon = new ImageIcon("assets/woodIcon.png").getImage();
        hoeIcon = new ImageIcon("assets/hoeIcon.png").getImage();
        seedIcon = new ImageIcon("assets/seedIcon.png").getImage();
        waterIcon = new ImageIcon("assets/waterIcon.png").getImage();
        axeIcon = new ImageIcon("assets/axe.png").getImage();
        pickaxeIcon = new ImageIcon("assets/pickaxe.png").getImage();
        rockIcon = new ImageIcon("assets/rockIcon.png").getImage();
        cropIcon = new ImageIcon("assets/cropIcon.png").getImage();
        fenceH = new ImageIcon("assets/fencehorizontal.png").getImage();
        fenceV = new ImageIcon("assets/fencevertical.png").getImage();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        if(shopOpen){
            drawShopUI(g);
            return;
        }
        //the game has 3 states
        if (gameState == GameState.START) {
            //costumazing the start state
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // background blue
            g2d.setColor(new Color(89, 201, 241));
            g2d.fillRect(0, 0, getWidth(), getHeight());
            // cental panel
            int pX = 50, pY = 40, pW = 380, pH = 400;
            Color SD_BROWN = new Color(107, 55, 16);
            Color SD_BEIGE = new Color(221, 160, 89);
            Color SD_DARK_TEXT = new Color(60, 30, 10);
            // panel shadow
            g2d.setColor(new Color(0, 0, 0, 40));
            g2d.fillRoundRect(pX + 5, pY + 5, pW, pH, 20, 20);
            // panel body
            g2d.setColor(SD_BEIGE);
            g2d.fillRoundRect(pX, pY, pW, pH, 20, 20);
            g2d.setColor(SD_BROWN);
            g2d.setStroke(new BasicStroke(5));
            g2d.drawRoundRect(pX, pY, pW, pH, 20, 20);
            // title
            String title = "FARM TO GAME";
            g2d.setFont(new Font("Serif", Font.BOLD, 42));
            // title shadow
            g2d.setColor(new Color(0, 0, 0, 60));
            g2d.drawString(title, 75, 100);
            // gold text
            g2d.setColor(new Color(255, 217, 33));
            g2d.drawString(title, 70, 105);
            // how to play
            g2d.setColor(SD_DARK_TEXT);
            g2d.setFont(new Font("Monospaced", Font.BOLD, 16));
            g2d.drawString("--- Basic knowledge about farms ---", 80, 140);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 12));
            g2d.drawString("Dig the soil using your hoe.", 75, 175);
            g2d.drawString("Plant the seed in the soil and then water them", 75, 195);
            g2d.drawString("Crops only grow during the night", 75, 215);
            g2d.drawString("and take 3 days to fully grow.", 75, 235);
            // game goal
            g2d.setFont(new Font("Monospaced", Font.BOLD, 20));
            g2d.drawString("--- THE GOAL ---", 145, 285);
            g2d.setFont(new Font("Monospaced", Font.ITALIC, 16));
            g2d.drawString("Grow crops, sell items, have fun!", 85, 315);
            g2d.setFont(new Font("Monospaced", Font.BOLD, 17));
            g2d.drawString("and BUY STARDEW VALLEY!", 115, 340);
            //show play button
            playButton.setVisible(true);
            return;
        }
        Farm currentMap = (gameState == GameState.FARM) ? farm : storeMap;
        for(int x=0;x<10;x++){
            for(int y=0;y<10;y++){
                Tile tile = currentMap.grid[x][y];
                switch(tile.type){
                    case FENCE_HORIZONTAL -> g.drawImage(fenceH,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case FENCE_VERTICAL -> g.drawImage(fenceV,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case SHOPKEEPER -> g.drawImage(shopkeeper,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case STORE -> g.drawImage(store,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case DOOR -> g.drawImage(door, x*tileSize, y*tileSize, tileSize, tileSize, null);
                    case GRASS -> g.drawImage(grass,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case SOIL -> g.drawImage(soil,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case SEED -> g.drawImage(seed,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case FLOOR -> g.drawImage(floorTile, x*tileSize, y*tileSize, tileSize, tileSize, null);
                    case WALL -> g.drawImage(wallTile, x*tileSize, y*tileSize, tileSize, tileSize, null);
                    case GROWING1 -> g.drawImage(plant1,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case GROWING2 -> g.drawImage(plant2,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case READY -> g.drawImage(crop,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case TREE -> g.drawImage(tree,x*tileSize,y*tileSize,tileSize,tileSize,null);
                    case ROCK -> g.drawImage(rock,x*tileSize,y*tileSize,tileSize,tileSize,null);
                }
                if(tile.watered && tile.type != TileType.READY){
                    g.setColor(new Color(0,0,255,40));
                    g.fillRect(x*tileSize,y*tileSize,tileSize,tileSize);
                }
            }
            if (gameWon) {
                // game state win
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // the background turns black
                g2d.setColor(new Color(0, 0, 0, 180));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                // victory panel
                int pX = 60, pY = 120, pW = 360, pH = 200;
                Color SD_BROWN = new Color(107, 55, 16);
                Color SD_BEIGE = new Color(221, 160, 89);
                Color SD_GOLD = new Color(255, 215, 0);
                // panel background
                g2d.setColor(SD_BEIGE);
                g2d.fillRoundRect(pX, pY, pW, pH, 30, 30);
                g2d.setColor(SD_GOLD);
                g2d.setStroke(new BasicStroke(5));
                g2d.drawRoundRect(pX, pY, pW, pH, 30, 30);
                // you win title
                String winText = "MISSION COMPLETE!";
                g2d.setFont(new Font("Serif", Font.BOLD, 28));
                // title border
                g2d.setColor(SD_BROWN);
                for(int i=-2; i<=2; i++) {
                    for(int j=-2; j<=2; j++) g2d.drawString(winText, 82 + i, 182 + j);
                }
                // text
                g2d.setColor(Color.WHITE);
                g2d.drawString(winText, 82, 182);
                // score
                g2d.setFont(new Font("Monospaced", Font.BOLD, 22));
                g2d.setColor(SD_BROWN);
                g2d.drawString("Final Score: " + score, 150, 230);
                //final message
                g2d.setFont(new Font("Monospaced", Font.ITALIC, 16));
                g2d.setColor(new Color(30, 80, 30)); // Verde închis
                g2d.drawString("You finally got Stardew Valley!", 90, 265);
                // restart message
                g2d.setFont(new Font("Monospaced", Font.PLAIN, 14));
                g2d.setColor(SD_BROWN);
            }

        }

        g.drawImage(playerSprite,player.x*tileSize,player.y*tileSize,tileSize,tileSize,null);
        drawHotbar(g);
        if(timeOfDay == TimeOfDay.EVENING){
            g.setColor(new Color(0,0,0,80));// to show that time passes the background turns darker
            g.fillRect(0,0,getWidth(),getHeight());
        }
        if(timeOfDay == TimeOfDay.NIGHT){
            g.setColor(new Color(0,0,0,150));// it turns the darkest at night
            g.fillRect(0,0,getWidth(),getHeight());
        }
    }

    void drawHotbar(Graphics g){
        int slotSize = 50;
        int startX = 50;
        int y = 420;
        // tring to copy the stardew valley money and day conter
        g.setFont(new Font("Monospaced", Font.BOLD, 16));
        g.setColor(Color.WHITE);
        g.drawString("Money: " + player.money,10,20);
        g.drawString("Day: " + currentDay,10,35);
        g.drawString("Time: " + timeOfDay,10,50);
        for(int i=0;i<player.hotbar.length;i++){
            if(i == player.selectedSlot) g.setColor(Color.YELLOW);
            else g.setColor(Color.GRAY);
            g.fillRect(startX+i*slotSize,y,slotSize,slotSize);
            g.setColor(Color.BLACK);
            g.drawRect(startX+i*slotSize,y,slotSize,slotSize);
            String slotItem = player.hotbar[i];
            Image icon = switch(slotItem){// to show icons in hotbar
                case "HOE" -> hoeIcon;
                case "SEED" -> seedIcon;
                case "WATER" -> waterIcon;
                case "AXE" -> axeIcon;
                case "PICKAXE" -> pickaxeIcon;
                case "CROP" -> cropIcon;
                case "WOOD" -> woodIcon;
                case "STONE" -> rockIcon;
                default -> null;
            };
            if(icon != null)
                g.drawImage(icon,startX+5+i*slotSize,y+5,40,40,null);
            int count = player.getItemCount(slotItem);
            if(count > 0 && (slotItem.equals("SEED") || slotItem.equals("CROP") || slotItem.equals("WOOD") || slotItem.equals("STONE")))
                g.drawString(""+count,startX+18+i*slotSize,y+45);
        }
    }

    void useTool(){
        if(gameState != GameState.FARM) return; // tools only used in farm
        String selected = player.getSelectedItem();
        Tile tile = farm.grid[player.x][player.y];
        switch(selected){
            case "HOE" -> {
                if(tile.type == TileType.GRASS) tile.type = TileType.SOIL;// turns grass in soil
                if(tile.type == TileType.READY){
                    tile.type = TileType.SOIL;
                    tile.watered = false;
                    player.addItem("CROP",1);// can collect crops
                }
            }
            case "SEED" -> {
                if(tile.type == TileType.SOIL && player.removeItem("SEED",1)){
                    tile.type = TileType.SEED;// turns from soil to seeded soil
                    tile.watered = false;
                }
            }

            case "WATER" -> {// water tile only if there is a crop or seed in the soil
                if((tile.type == TileType.SEED ||
                        tile.type == TileType.GROWING1 ||
                        tile.type == TileType.GROWING2) && !tile.watered){
                        tile.watered = true;
                }
            }

            case "AXE" -> {
                if(tile.type == TileType.TREE){
                    tile.type = TileType.GRASS;
                    player.addItem("WOOD",1);// break tree
                }
            }

            case "PICKAXE" -> {
                if(tile.type == TileType.ROCK && !tile.border){
                    tile.type = TileType.GRASS;
                    player.addItem("STONE",1);// break stone
                }
            }
        }
    }

    void createStoreMap() { //create store on player entering
        for(int x = 0; x < 10; x++){
            for(int y = 0; y < 10; y++){
                storeMap.grid[x][y] = new Tile();
                storeMap.grid[x][y].type = TileType.FLOOR;
                if(x==0 || y==0 || x==9 || y==9){
                    storeMap.grid[x][y].type = TileType.WALL;
                    storeMap.grid[x][y].border = true;
                }
            }
        }
        // spawn shopkeeper
        storeMap.grid[shopkeeperX][shopkeeperY].type = TileType.SHOPKEEPER;
        storeMap.grid[shopkeeperX][shopkeeperY].border = true; // don't walk on shopkeeper
        // spawn player
        storeMap.grid[storeSpawnX][storeSpawnY].type = TileType.FLOOR;
        storeMap.grid[storeSpawnX][storeSpawnY].border = false;
        // door below player
        storeMap.grid[doorX][doorY].type = TileType.DOOR;
        storeMap.grid[doorX][doorY].border = false; // player can stand on door
         }

    void updateTime(){// the game implements time passing
        time++; // time goes by
        // the game has 3 time stages
        if(time < dayLength/3) timeOfDay = TimeOfDay.DAY; // day time takes normal speed in order for the shop to b open more
        else if(time < 2*dayLength/3) {
            timeOfDay = TimeOfDay.EVENING;
            time+=3;// the game goes by faster in the evening
        }
        else {
            timeOfDay = TimeOfDay.NIGHT;
            time+=4;// the game goes even faster during the night so the crops grow faster and the player doesn't get bored
        }
        if(time >= dayLength) newDay();// if time over 90 it counts as a new day
        if(gameWon) return;
        repaint();
    }

    void newDay(){
        time = 0;
        currentDay++;// shows up in left corner
        for(int x=0;x<farm.grid.length;x++){
            for(int y=0;y<farm.grid[0].length;y++){
                Tile tile = farm.grid[x][y];
                if(tile.watered){// only if soil with seed watered the plants grow
                    if(tile.type == TileType.SEED) tile.type = TileType.GROWING1;
                    else if(tile.type == TileType.GROWING1) tile.type = TileType.GROWING2;
                    else if(tile.type == TileType.GROWING2) tile.type = TileType.READY;
                }
                if(tile.type == TileType.SEED ||
                        tile.type == TileType.GROWING1 ||
                        tile.type == TileType.GROWING2){
                    tile.watered = false;// if not watered it doesn't grow
                }
            }
        }
    }

    void openStore() {
        shopOpen = true;
        buildShopButtons();
    }

    void drawShopUI(Graphics g) {// the shop UI
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(new Color(0,0,0,150));
        g2d.fillRect(0,0,getWidth(),getHeight());
        // panel
        int x = 60, y = 60, w = 360, h = 360;
        g2d.setColor(new Color(221,160,89));
        g2d.fillRoundRect(x,y,w,h,20,20);
        g2d.setColor(new Color(107,55,16));
        g2d.setStroke(new BasicStroke(4));
        g2d.drawRoundRect(x,y,w,h,20,20);
        // text
        g2d.setFont(new Font("Monospaced", Font.BOLD, 18));
        g2d.setColor(Color.BLACK);
        g2d.drawString("SHOP", 200, 90);
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 14));
        g2d.drawString("Money: " + player.money, 80, 120);
        g2d.drawString("Seeds: " + player.getItemCount("SEED"), 80, 140);
        g2d.drawString("Crops: " + player.getItemCount("CROP"), 80, 160);
        g2d.drawString("Wood: " + player.getItemCount("WOOD"), 80, 180);
        g2d.drawString("Stone: " + player.getItemCount("STONE"), 80, 200);
        // buttons in order to look similar to stardew valley store panel
        for(ShopButton b : shopButtons){
            if(b.label.contains("5g") && player.money < 5) b.enabled = false;
            else if(b.label.contains("25g") && player.money < 25) b.enabled = false;
            else if(b.label.contains("100g") && player.money < 100) b.enabled = false;
            else b.enabled = true;
            b.draw(g2d, mouseX, mouseY);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();
        int newX = player.x;// calculate the movement
        int newY = player.y;
        if (key == KeyEvent.VK_W) newY--;
        if (key == KeyEvent.VK_S) newY++;
        if (key == KeyEvent.VK_A) newX--;
        if (key == KeyEvent.VK_D) newX++;
        Farm currentMap = (gameState == GameState.FARM) ? farm : storeMap;
        if (newX >= 0 && newX < 10 && newY >= 0 && newY < 10) {
            Tile target = currentMap.grid[newX][newY];
            // player can move if not on a border or door tile
            if (!target.border || target.type == TileType.DOOR) {
                player.x = newX;
                player.y = newY;
            }
        }
        Tile currentTile = currentMap.grid[player.x][player.y];
        // store logic
        if (currentTile.type == TileType.STORE || currentTile.type == TileType.DOOR) {
            if (gameState == GameState.FARM) {
                // enter store
                if (timeOfDay == TimeOfDay.DAY) {
                    gameState = GameState.STORE;
                    player.x = storeSpawnX;
                    player.y = storeSpawnY;

                    JOptionPane.showMessageDialog(this,
                            "Shopkeeper: Welcome to the store! Feel free to browse.");
                } else {
                    // is the store is not open the player can not enter and shows a message
                    if (!shopOpen) {
                        JOptionPane.showMessageDialog(this,
                                "The store is closed at this time. Come back during the day.");
                    }
                }
            } else if (gameState == GameState.STORE) {
                // exit store
                gameState = GameState.FARM;
                player.x = 8;
                player.y = 2;
            }
        }

        // use tool
        if (key == KeyEvent.VK_SPACE && !shopOpen) {
            useTool();
        }

        // 3selecting in the hotbar
        if (key >= KeyEvent.VK_1 && key <= KeyEvent.VK_8) {
            player.selectSlot(key - KeyEvent.VK_1);
        }

        // interacting with shopkeeper
        if (gameState == GameState.STORE) {
            int px = player.x;
            int py = player.y;
            boolean nearShopkeeper = (px == shopkeeperX && py == shopkeeperY + 1) ||
                    (px == shopkeeperX && py == shopkeeperY - 1) ||
                    (px == shopkeeperX + 1 && py == shopkeeperY) ||
                    (px == shopkeeperX - 1 && py == shopkeeperY);
            if (key == KeyEvent.VK_SPACE && nearShopkeeper) {
                openStore();
            }
        }

        if (gameWon) return;

        repaint();
    }
    void restartGame(){// restart game intermediar state

        farm = new Farm(10,10);
        storeMap = new Farm(10,10);
        createStoreMap();
        // spawn player
        player = new Player();
        player.x = 5;
        player.y = 5;
        // goes back to starting state
        gameState = GameState.START;
        playButton.setVisible(true);
        // reinitializing the starting values
        gameWon = false;
        score = 0;
        time = 0;
        currentDay = 1;
        timeOfDay = TimeOfDay.DAY;
        restartButton.setVisible(false);
        repaint();
    }

    class ShopButton {// shop buttons to look more similar to stardew valley shop panel
        Rectangle bounds;
        String label;
        Runnable action;
        boolean enabled = true;
        ShopButton(int x, int y, int w, int h, String label, Runnable action) {
            this.bounds = new Rectangle(x, y, w, h);
            this.label = label;
            this.action = action;
        }
        void draw(Graphics2D g2d, int mouseX, int mouseY) {
            boolean hover = bounds.contains(mouseX, mouseY);
            if(!enabled){
                g2d.setColor(Color.GRAY);// if the player can not buy the item it shows it gray
            } else if(hover){
                g2d.setColor(new Color(255, 220, 120)); // hover color
            } else {
                g2d.setColor(new Color(240, 200, 120));// else the player can buy the item
            }
            g2d.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 10,10);
            g2d.setColor(Color.BLACK);
            g2d.drawRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 10,10);
            g2d.drawString(label, bounds.x + 10, bounds.y + 20);
        }
        void click() {
            if(enabled && action != null) action.run();
        }
    }

    void buildShopButtons() {
        shopButtons.clear();
        int x = 80;
        int y = 220;
        int w = 300;
        int h = 30;
        int gap = 40;
        shopButtons.add(new ShopButton(300, 80, 60, 30, "EXIT", () -> {// exit button
            shopOpen = false;
        }));
        shopButtons.add(new ShopButton(x,y,w,h,"Buy Seed x1 (5g)", () -> {// buy one seed
            if(player.money >= 5){
                player.money -= 5;
                player.addItem("SEED",1);
            }
        }));
        shopButtons.add(new ShopButton(x,y+=gap,w,h,"Buy Seed x5 (25g)", () -> {// buy more seeds
            if(player.money >= 25){
                player.money -= 25;
                player.addItem("SEED",5);
            }
        }));
        // only sell all because it goes faster in shop panel for both wood and stone
        shopButtons.add(new ShopButton(x,y+=gap,w,h,"Sell ALL Crops", () -> {
            int amt = player.getItemCount("CROP");
            player.removeItem("CROP", amt);
            player.money += amt * 10;
            score += amt * 10;
        }));
        shopButtons.add(new ShopButton(x,y+=gap,w,h,"Sell ALL Wood", () -> {
            int amt = player.getItemCount("WOOD");
            player.removeItem("WOOD", amt);
            player.money += amt * 3;
            score += amt * 3;
        }));
        shopButtons.add(new ShopButton(x,y+=gap,w,h,"Sell ALL Stone", () -> {
            int amt = player.getItemCount("STONE");
            player.removeItem("STONE", amt);
            player.money += amt * 4;
            score += amt * 4;
        }));
        // main goal
        shopButtons.add(new ShopButton(x,y+=gap,w,h,"⭐ Buy Stardew (100g)", () -> {
            if(player.money >= 100){
                player.money -= 100;
                gameWon = true;
                shopOpen = false;
                restartButton.setVisible(true);
            }
        }));
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(!shopOpen) return;
        for(ShopButton b : shopButtons){
            if(b.bounds.contains(e.getPoint())){
                b.click();
            }
        }
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e){
        mouseX = e.getX();
        mouseY = e.getY();
        repaint();
    }

    public void mousePressed(MouseEvent e){}
    public void mouseReleased(MouseEvent e){}
    public void mouseEntered(MouseEvent e){}
    public void mouseExited(MouseEvent e){}
    @Override
    public void mouseDragged(MouseEvent e){}
    @Override
    public void keyReleased(KeyEvent e){}
    @Override
    public void keyTyped(KeyEvent e){}

}
