/*
* Esraa Kandil
* Pixel
* Pixel class for SpaceInvaders.java, carries the information about each pixel in the shields, such as their rect and whether they are coloured or not
*/

import java.awt.*;

class Pixel{
    Rectangle rect;//stores the rect of the pixel
    boolean state;//is the pixel coloured in or not
  
    public Pixel(Rectangle r){
      rect = r;
      state = false;//pixels are not clear to start with
    }
  
    public boolean getState(){
      return state;//returns whether the pixel is clear(transparent)
    }
  
    public void setState(boolean c){
      state = c;//sets the state of the pixel to the parameter passed in
    }

    public Rectangle getRect(){
      return rect;//returns the rect of the pixel
    }
  
    public boolean intersects(Bullets b){
      Rectangle bullet = b.getRect();//gets the rect for the bullet
      return rect.intersects(bullet);//returns whether the bullet hit that pixel
    }
  }
