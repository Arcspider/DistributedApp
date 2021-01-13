package zombie_Client;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Window extends JFrame {

    private static final long serialVersionUID = 1512593011545432713L;
    
    private String title;
    
    private ImageIcon image;
    private JLabel label;
    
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
        setLayout(null);
        image = new ImageIcon ("zombie.jpg");
        label = new JLabel(image);
        label.setBounds(0, 0, 800, 600);
        add(label);
    }
    
    public void setTitle(String title) {
    	this.title = title;
    }
    
}
