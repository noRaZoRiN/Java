import processing.core.PApplet;

public class chess extends PApplet {

    int x;
    int y;
    int customWidth = 900;
    int customHeight = 900;

    @Override
    public void settings() {
        size(customWidth, customHeight);
    }

    @Override
    public void setup() {
    }

    @Override
    public void draw() {
        x = customWidth / 3;
        y = customHeight / 3;

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {

                int cellX = x + j * 50;
                int cellY = y + i * 50;

                if (mouseX >= cellX && mouseX <= cellX + 50 &&
                        mouseY >= cellY && mouseY <= cellY + 50) {
                    fill(0, 0, 255);
                } else {
                    fill(255, 255, 255);
                }

                square(cellX, cellY, 50);
            }
        }
    }

    public static void main(String[] args) {
        PApplet.main("chess");
    }
}