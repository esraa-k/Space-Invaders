/*
* Esraa Kandil
* Bullets
* The Bullets class for SpaceInvaders.java, carries all the info about each bullet and its methods, such as draw and move
*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

class Bullets {
    private int x, y, vy;//x and y coordinates, and y velocity of the bullet

    public Bullets(int xx, int yy){
        x = xx;
        y = yy - 20;
        vy = -10;
    }

    public int getX(){
        return x;//returns x coordinate
    }
    public int getY(){
        return y;//returns y coordinate
    }
    public void move(int i){//parameter neg one of pos one
        y += vy * i;//moves bullet in proper direction depending on whether from player or alien
    }

    public Rectangle getRect(){
        return new Rectangle(x, y, 5, 20);//returns rect for bullet
    }

    public void draw(Graphics g){
        g.setColor(Color.WHITE);//bullet colour
        g.fillRect(x, y, 5,20);//draws bullet at its x and y 
    }
}
