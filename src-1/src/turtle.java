public class turtle {
    public int x, y;
    public int direction;

    public turtle(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.direction = 0;
    }

    public void turnRight() {
        direction = (direction + 1) % 4;
    }

    public void turnLeft() {
        direction = (direction + 3) % 4;
    }

    public char getSymbol() {
        switch (direction) {
            case 0: return '^';
            case 1: return '>';
            case 2: return 'v';
            case 3: return '<';
            default: return '?';
        }
    }
}