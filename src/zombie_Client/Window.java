package zombie_Client;

import java.awt.Dimension;

import javax.swing.JFrame;

public class Window extends JFrame {

    private static final long serialVersionUID = 1512593011545432713L;
    
    private String title;

    public Window(int width, int height, String title, Game game) {
    	this.title = title;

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
    
    public void setTitle(String title) {
    	this.title = title;
    }
}
