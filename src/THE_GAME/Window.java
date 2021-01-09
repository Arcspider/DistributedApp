package THE_GAME;

import java.awt.Canvas;
import java.awt.Dimension;

import javax.swing.JFrame;

public class Window extends JFrame {

    private static final long serialVersionUID = 1512593011545432713L;

    public Window(int width, int height, String title, Game game) {

        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setTitle(title);

        setFocusable(true);
        requestFocus();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        add(game);
        setVisible(true);
        game.gameStart();
    }
}
