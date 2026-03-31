public class Tile {
    TileType type;
    boolean watered;
    int growth;
    boolean border; // border means the player can not step on them / interact

    public Tile() {
        type = TileType.GRASS;
        watered = false;
        growth = 0;
        border = false;
    }
}