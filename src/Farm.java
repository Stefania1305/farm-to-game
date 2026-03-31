import java.util.Random;
public class Farm {
    Tile[][] grid;
    public Farm(int width, int height) {
        grid = new Tile[width][height];
        Random random = new Random();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Tile();
                if (x == 0 || y == 0 || x == width - 1 || y == height - 1) {
                    grid[x][y].border = true;
                    // order made of fences
                    if (y == 0 || y == height - 1) {
                        grid[x][y].type = TileType.FENCE_HORIZONTAL;
                    }
                    // border made of fences
                    else {
                        grid[x][y].type = TileType.FENCE_VERTICAL;
                    }
                }
                else {
                    // the store is the most left corner always
                    if (x == 8 && y == 1) {
                        grid[x][y].type = TileType.STORE;
                    }
                    int r = random.nextInt(10); // the trees and stones spawn random am every farm map
                    if (r == 0) grid[x][y].type = TileType.TREE;
                    else if (r == 1) grid[x][y].type = TileType.ROCK;
                }
            }
        }
        createShop(width, height);
    }
    void createShop(int width, int height){
        int shopX = width - 2;
        int shopY = 1;
        grid[shopX][shopY].type = TileType.STORE;

    }
    public void grow() {
        for (int x = 0; x < grid.length; x++) {
            for (int y = 0; y < grid[0].length; y++) {
                Tile tile = grid[x][y];
                if(tile.watered){ // how the crops grow in 4 stages from seed in soil to ready when player harvest
                    if(tile.type == TileType.SEED){
                        tile.type = TileType.GROWING1;
                    }
                    else if(tile.type == TileType.GROWING1){
                        tile.type = TileType.GROWING2;
                    }
                    else if(tile.type == TileType.GROWING2){
                        tile.type = TileType.READY;
                    }

                }

            }
        }

    }
}