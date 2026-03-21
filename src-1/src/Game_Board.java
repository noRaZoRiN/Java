public class Game_Board {
    private final int size;
    private char[][] grid;

    public Game_Board(int size) {
        this.size = size;
        this.grid = new char[size][size];
        clear();
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = '.';
            }
        }
    }

    public void update(turtle Turtle) {
        clear();
        if (Turtle.x >= 0 && Turtle.x < size && Turtle.y >= 0 && Turtle.y < size) {
            grid[Turtle.y][Turtle.x] = Turtle.getSymbol();
        }
    }

    public void print() {
        for (char[] r : grid) {
            for (char c : r) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    public int getSize() { return size; }
}