/*
* Esraa Kandil
* Aliens
* Aliens class for SpaceInvaders.java, carries the neccessary information and methods for the aliens in the game, such as move, draw, and shoot 
*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;

class Aliens {
    private int x, y, vx, vy, points;//x and y coordinate for the alien, the x and y velocity of the alien, and the aliens point value
    private String currentPic;//holds the current picture of the alien --> for each alien(except mystery UFO) there is a image a and image b which switches each time they move
    private Image alienPic, mysteryPic;//image for aliens

    public Aliens(int x, int y, int val, int dir){
        this.x = x;
        this.y = y;
        points = val;
        currentPic = "a";//starting with image a
        if(points >= 50){//if its the mystery ufo then could move either right or left
            vx = 5 * dir;//when object created will decide which way (represented by neg or pos one) and will be multilplied to the x velocity
        }
        else{
            vx = 10;//otherwise starting velocity is ten
        }
        vy = 50;//y velocity is 50(this wont effect the mystery UFO as it has no movement in the y direction)
        if(points < 50){//if its not mystery ufo
            alienPic = new ImageIcon("alien "+points/10+"a.png").getImage();//loads image from file
        }
        else{//if its is the mystery UFO (had to do this separately because points is not always the same for UFO)
            mysteryPic = new ImageIcon("alien 4a.png").getImage();//loads image from file
        }
    }

    public void changePic(int val){//for the aliens that can change picture
        if(currentPic.equals("a")){//if its currently on the 'a' picture
            currentPic = "b";//switches to 'b'
        }
        else{//if on 'b' picture
            currentPic = "a";//switches to 'a'
        }
        alienPic = new ImageIcon("alien "+points/10+currentPic+".png").getImage();//reloads desired alien picture
    }

    public int getX(){
        return x;//returns x coordinate of the alien
    }
    public int getY(){
        return y;//returns y coordinate of the alien
    }
    public void changeDir(){
        vx *= -1;//changes the direction of the aliens(from left to right to left)
    }
    public void downOneLevel(){
        y += vy;//adds to velocity y to make them go down a level
    }
    public int getPointVal(){
        return points;//returns the point value of the alien
    }

    public void shoot(ArrayList<Bullets> b){//if the alien shoots
        Bullets newb = new Bullets(x+17,y+50);//creates new bullet object at the x and y coordinate
        b.add(newb);//adds the bullet to the arraylist passed in (only arraylist used as parameter is enemybullets from SpaceInvadersPanel)
    }

    public void move(){
        x += vx;//adding velocity x to to x coordinate
    }

    public Rectangle getRect(){//returns the rect of the alien
        if(points > 50){//rect for mystery ufo
            return new Rectangle(x, y, 80, 54);
        }
        else{//rect for other aliens
            return new Rectangle(x, y, 50, 50);
        }
    }

    public void draw(Graphics g){//draws image for alien at x and y coordinate
        if(points < 50){
            g.drawImage(alienPic,x,y,null);
        }
        else{
            g.drawImage(mysteryPic, x, y, null);
        }
    }
}
