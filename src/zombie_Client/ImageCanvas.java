package zombie_Client;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class ImageCanvas extends Canvas {
    Image i;
    public ImageCanvas( Image i ) {
       this.i = i;
       MediaTracker mt = new MediaTracker(this);
       mt.addImage(i, 0);
try {
         mt.waitForAll();
} catch (InterruptedException e) {
  e.printStackTrace();
          //Debug 2
  System.out.println("Couldn't wait for load!");
}
       //Debug 3
System.out.println("Error loading: "
                            +mt.isErrorAny());
    }
    public void paint( Graphics g ) {
       boolean b = g.drawImage( i, 0, 0, this );
       //Debug 4
       System.out.println("drawImage: "+b);
if (!b) repaint();
    }

    public Dimension getPreferredSize() {
       int w = i.getWidth( this );
int h = i.getHeight( this );
return new Dimension( w, h );
    }
 }

