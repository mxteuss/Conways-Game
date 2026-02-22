
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GameOfLife extends JFrame{

    int height = 50;
    int width = 50;
    boolean [][] grid =  new boolean[height][width];
    JButton [][] cells;

    public GameOfLife() {
        Random rand = new Random();


        cells = new JButton[height][width];
        setSize(500, 500);
        setLayout(new GridLayout(height,width));

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = rand.nextInt(100) < 60;
                JButton temp = new JButton();
                if (grid[i][j]) {
                    temp.setBackground(Color.GREEN);
                }
                else {
                    temp.setBackground(Color.WHITE);
                }
                add(temp);
                cells[i][j] = temp;
            }
        }

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Timer timer = new Timer(100, e -> {

            boolean[][] temp = new boolean[height][width];
            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    int count = countNeighboors(i, j);

                    if (grid[i][j]) {
                        if (count < 2) {
                            temp[i][j] = false;
                        }
                        if (count == 2 || count == 3) {
                            temp[i][j] = true;
                        }
                        if (count > 3){
                            temp[i][j] = false;
                        }
                    }
                    else {
                        temp[i][j] = (count == 3);
                    }
                }
            }
            grid = temp;

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    if (grid[i][j]) {
                     cells[i][j].setBackground(Color.GREEN);}
                    else  {cells[i][j].setBackground(Color.WHITE);}
                }
                }
        });

        timer.start();
    }

    int countNeighboors (int x, int y){
        int count = 0;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i >= 0 && j >= 0 && i < height && j < width) {
                    if (grid[i][j]) {
                        count++;
                    }
                }
            }
        }
        if (grid[x][y]) {
            count--;
        }
        return count;
    }

    public static void main(String[] args) {
    new GameOfLife();
    }

}