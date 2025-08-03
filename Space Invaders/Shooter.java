/*
* Esraa Kandil
* Shooter
* Shooter class for SpaceInvaders.java, carries information and methods for the games shooter, such as number of lives, draw, and move
*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;

class Shooter {
    private int x, left, right, BulletTimer, numLives;//x coordinate, left and right keys on the keyboard(the arrows), timer for bullets(when the player can shoor), and the number of lives the shooter has
    private boolean countDown;//true or false for whether to do the count down after a bullet is shot
    private Image shooterPic;//image for the shooter
    
    public Shooter(int l, int r){
        x = 400;//x will start at 400
        left = l;
        right = r;
        numLives = 3;//max number of lives is 3
        BulletTimer = 25;//every 25 frames can shoot
        countDown = false;//countdown start false
        shooterPic = new ImageIcon("Laser Cannon1.png").getImage();//loads image for shooterW
    }

    public int getX(){//returns x coordinate of the shooter
        return x;
    }
    public int getNumLives(){
        return numLives;//returns the number of lives for the shooter
    }
    public void loseLive(){
        numLives -= 1;//subtracts one lvie from the shooter
    }
    public void newLife(){
        if(numLives < 3){//if they dont already have max health
            numLives += 1;//add one life
        }
    }

    public void move(boolean []keys, ArrayList<Bullets> b){
        if(keys[left] && x > 0){//if the left key is clicked
            x -= 10;//x coord decreases moving shooter left
        }
        if(keys[right] && x < 800 - 122){//if right key is pressed
            x += 10;//x coord increases moving shooter right
        }
        if(keys[32] && BulletTimer == 25){//if space bar is hit and bullet timer is 25
            countDown = true;//starts the countdown
            Bullets newb = new Bullets(x+61,550); //creates new bullet obect
            b.add(newb);//adds bullet to arraylist
        }
        if(countDown == true){//if count down is true
            BulletTimer -= 1;//bullet timer decreases
            if(BulletTimer == 0){//once bullet timer runs out
                BulletTimer = 25;//resets bullet timer
                countDown = false;//sets count down to false
            }
        }
    }

    public Rectangle getRect(){
        return new Rectangle(x, 550, 122, 50);//returns shooters rect
    }

    public void draw(Graphics g){
        g.drawImage(shooterPic,x,550,null);//draws the shooters pic at x and y coord
        for(int i = 0; i < numLives; i++){
            g.drawImage(shooterPic,530+i*80,0,null);//draws the shooters pic for every life they have at the top of the screen
        }
    }
}
