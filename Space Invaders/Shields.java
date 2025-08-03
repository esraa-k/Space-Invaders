/*
* Esraa Kandil
* Shields
* Shields class for SpaceInvaders.java, carries the information and relevant methods for the shields in the game, such as draw which paints them on the screen, and checking for bullets hitting and deleting relevant pixels
*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.awt.image.BufferedImage;
import javax.imageio.*;
import java.io.*;

class Shields {
    private int x,y, rectWidth, rectHeight;//x and y coordinate of the shield, width and height of individual pixels that make up shield
    private BufferedImage shield;//image for the shield
    private ArrayList<Pixel> pixels = new ArrayList<Pixel>();//pixels in the shield

    public Shields(int xx, int yy){
        x = xx;
        y = yy;
        rectWidth = 5;
        rectHeight = 5;
        int count=0;
        try {//read png image and stores as buffered image
            shield = ImageIO.read(new File("shields.png"));
        }
        catch(IOException ex){
            System.out.println(ex);
        }
        
        for(int i = x; i < x + 75; i += rectWidth){//iterates through the different x coordinates for the shields pixels
            for(int j = y; j < y + 50; j += rectHeight){//iterates through the different y coordinates for the shields pixels
                if( i < x + 20 || i >= x + 55 || j < y + 25 ){//to get the parts that are triangular at the bottom middle of the shield
                    pixels.add(new Pixel(new Rectangle(i, j, rectWidth, rectHeight)));//creates pixel object
                }
                if( i < x + 30 && j < y + 30 || i  >= x + 45 && j < y + 30 ||  i < x + 25 && j < y + 35 || i  >= x + 50 && j < y + 35 ){//to get the parts that are triangular at the bottom middle of the shield
                    count++;
                    pixels.add(new Pixel(new Rectangle(i, j, rectWidth, rectHeight)));//creates pixel object
                }
            }
        }
    }

    public void deleteRect(){//will 'delete' the pixel from the shield
        Pixel toDelete = null;//sets pixel to delete as null to start
        for(Pixel p : pixels){//will go though all the pixels in the arraylist
            if(p.getState()){//if their state is true(clear)
              toDelete = p;//it will be deleted from the arraylist
            }
        }
        pixels.remove(toDelete);//will remove that pixel from the array list
    }

    public void shieldHit(int xx, int yy, int w, int h, Bullets b, ArrayList<Bullets> bs){
        for(Pixel p: pixels){//will check all the pixels in the shield(that are not transparent)
            if(p.intersects(b)){//if they intersect the bullet
                bs.add(b);//will add bullet to the arraylist (in this case it will only be used for the bullet arraylists from the SpaceInvadersPanel)
                p.setState(true);//will set the pixels state to true(transparent)

                for(int i = (int)p.getRect().getX(); i < (int)p.getRect().getWidth() + (int)p.getRect().getX(); i++){
                    for(int j =(int) p.getRect().getY(); j <(int) p.getRect().getHeight() + (int) p.getRect().getY(); j++){
                        shield.setRGB(i - x,j - y, 0x00000000);//will set the area where the pixel collided as transparent
                    }
                }
            }
        }
    }

    public void draw(Graphics g){
        g.drawImage(shield,x,y,null);//draws the buffered image at the shields x and y coordinates
    }
}