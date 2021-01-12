package zombie_Client;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Window extends JFrame {

    private static final long serialVersionUID = 1512593011545432713L;
    
    private String title;
    
    private ImageIcon image1;
    private JLabel label1;
    private ImageIcon image2;
    private JLabel label2;

    public Window(int width, int height, String title, Game game) {
    	this.title = title;
    	
    	
    	//setLayout(new FlowLayout());
    	//image1 = new ImageIcon(getClass().getResource("zombie.jpeg"));
    	//label1 = new JLabel(image1);
    	//add(label1);
    	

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

