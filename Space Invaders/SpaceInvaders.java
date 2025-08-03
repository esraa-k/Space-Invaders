/*
* Esraa Kandil
* SpaceInvaders
* Similar to Space Invaders game
*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

class SpaceInvaders extends JFrame{
    
    public SpaceInvaders(){
        super("Space Invaders");//title of window that it opens
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//so that the program ends when the window is closed
        add(new SpaceInvadersPanel());//adds the space invader panel
        pack();
        setVisible(true);//sets the window to be visible
    }

    public static void main(String []args){
        SpaceInvaders game = new SpaceInvaders();//creats space invaders object
    }
}