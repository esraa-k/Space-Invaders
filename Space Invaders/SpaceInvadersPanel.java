/*
* Esraa Kandil
* Space Invaders Panel
* Contains all the game logic for SpaceInvaders.java
*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.io.*;
import java.util.Scanner;

class SpaceInvadersPanel extends JPanel implements ActionListener, MouseListener, KeyListener{
    Timer myTimer;
    boolean [] keys;//array for the different keys on the keyboard
    private Shooter player;//shooter object for player
    private ArrayList<Aliens> enemies = new ArrayList<Aliens>();//aliens arraylist
    private ArrayList<Shields> shields = new ArrayList<Shields>();//shields arraylist
    private int score, EnemyTimer, enemyMoveTimer, highScore, levelUpSpeed;//score keeps track of curretn score, enemytimer is a timer for when the enmy should move, enemymovetimer is the interval they will move at, highscore is the highscore of the game, levelUpSpeed keeps track of how many times the vx of the aliens changed
    private ArrayList<Bullets> pBullets = new ArrayList<Bullets>();//arraylist for the player bullets
    private ArrayList<Bullets> eBullets = new ArrayList<Bullets>();//arraylist for the alien bullets
    private int [] mysteryAlienPts = {50,100,150,200,300};//possible point values for the ufo
    private String gameScreen, ptDisplay = " ", loseLifeDisplay = " ";//strings to keep track of game screen, and ptDisplay is for when a UFO is hit so the user knows how much it was worth, and loseLifeDisplay holds info to display that player lost a life
    private Image introPic, endPic;//images for the beginning and end of the game

    public void highScore(){//will read the high score from the text file
        try{
            Scanner infile = new Scanner(new File("HighScore.txt"));
            highScore = Integer.parseInt(infile.nextLine());//stores in highscore variable
        }
        catch(FileNotFoundException ex){
            System.out.println(ex);
        }
    }


    public SpaceInvadersPanel(){

        player = new Shooter(KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT);
        newEnemies();
        for(int i = 100; i < 601; i += 150){//iterates through x coordinates for the shields
            Shields s = new Shields(i, 450);
            shields.add(s);
        }

        setPreferredSize(new Dimension(800,600));
        keys = new boolean[2000];
        setFocusable(true);
        requestFocus();
        addMouseListener(this);
        addKeyListener(this);
        myTimer = new Timer(20, this);
        myTimer.start();
        
        EnemyTimer = 51;
        enemyMoveTimer = 50;
        gameScreen = "intro";//game starts with intro
        introPic = new ImageIcon("start.jpg").getImage();//loads images for the different screens
        endPic = new ImageIcon("end.png").getImage();
    }
    public void newEnemies(){//creates new alien objects at the proper x and y coordinates for the start of the game
        for(int i = 150; i < 640; i += 45){
            for(int y = 100; y < 301; y += 50){
                if(y < 150){
                    Aliens a = new Aliens(i, y, 30, 1);
                    enemies.add(a);
                }
                else if(y < 250){
                    Aliens a = new Aliens(i, y, 20, 1);
                    enemies.add(a);
                }
                else{
                    Aliens a = new Aliens(i, y, 10, 1);
                    enemies.add(a);
                }
            }
        }
    }

    public void moveAll(){//for when an alien hits the side of the screen, changes all aliens(except UFO) direction and moves them down a level
        for(Aliens a : enemies){
            if(a.getPointVal() < 50){
                a.changeDir();
                a.downOneLevel();
            }
        }
    }
    public ArrayList<Aliens> getNumAliens(int ptVal){//returns an arraylist with all the aliens of that point value
        ArrayList<Aliens> numAliens = new ArrayList<Aliens>();
        for(Aliens a : enemies){
            if(a.getPointVal() == ptVal){
                numAliens.add(a);
            }
        }
        return numAliens;
    }
    public void alienShoot(){//randomly chooses a 30 point alien to shoot
        Random rand = new Random();
        boolean shoot = rand.nextBoolean();//50% chance to shoot each time
        if(shoot){
            int alienSize = getNumAliens(30).size();
            int alienChosen = rand.nextInt(alienSize);
            Aliens alienShooter = getNumAliens(30).get(alienChosen);
            alienShooter.shoot(eBullets);
        }
    }
    public void mysteryUFO(){//creats a UFO(aliens) object to go in a random direction
        Random rand = new Random();
        boolean dir = rand.nextBoolean();
        if(dir){
            Aliens a = new Aliens(0, 50, mysteryAlienPts[rand.nextInt(5)], 1);
            enemies.add(a);
        }
        else{
            Aliens a = new Aliens(650, 50, mysteryAlienPts[rand.nextInt(5)], -1);
            enemies.add(a);
        }
    }

    public void move(){
        EnemyTimer -= 1;

        if(EnemyTimer == 0){
            EnemyTimer = 500;//enemyTimer resets once it hits 0
        }
        if(EnemyTimer == 500){//once enemyTimer resets 1 in 8 chance of UFO being created
            Random rand = new Random();
            int UFO = rand.nextInt(8);
            if(UFO == 0){
                mysteryUFO();
            }
        }
        
        player.move(keys, pBullets);

        if(EnemyTimer % enemyMoveTimer == 0){//if interval that they move
            for(Aliens enemy : enemies){//will move the alien and change their picture
               if(enemy.getPointVal() < 50){
                    enemy.move();
                    enemy.changePic(enemy.getPointVal());
               } 
            }
            for(Aliens enemy : enemies){//once it gets far enough to right or left will moveAll
                if(enemy.getPointVal() < 50){
                    if(enemy.getX() <= 100 || enemy.getX()+10 >= 700){
                        moveAll();
                        break;
                    }
                }
            }
            for(Aliens enemy : enemies){//if they get to the bottom of the screen game ends
                if(enemy.getY() >= 550){
                    gameScreen = "end";
                    break;
                }
            }
        }
        for(Aliens enemy : enemies){//moves the ufo because it moves at diffrerent times than other aliens
            if(enemy.getPointVal() >= 50){
                enemy.move();
            }
        }
        if(EnemyTimer % 30 == 0 && getNumAliens(30).size() > 0){//every 30 frames alien shoot
            alienShoot();
        }
        for(Bullets b : pBullets){//moves palyer bullets
            b.move(1);
        }
        for(Bullets b : eBullets){//moves alien bullets
            b.move(-1);
        }
    }

    public void removeElements(){//if anything is hit by bullet or if goes out of bounds(bullets or myster UFO)
        ArrayList<Bullets> bremovep = new ArrayList<Bullets>();//arraylist for bullets to remove for player
        ArrayList<Bullets> bremovee = new ArrayList<Bullets>();//same but for enemies
        ArrayList<Aliens> aremove = new ArrayList<Aliens>();//aliens to remove
        for(Bullets b : pBullets){
            for(Aliens a : enemies){
                if(b.getRect().intersects(a.getRect())){//if player hits alien
                    score += a.getPointVal();//adds to score
                    if(a.getPointVal() >= 50){
                        ptDisplay = a.getPointVal() + " "+EnemyTimer+" "+a.getX();//the socre + the time + xCoord to know what to display, how long to display, and where to display
                    }
                    bremovep.add(b);
                    aremove.add(a);
                }
            }
            for(Shields s : shields){
                s.shieldHit(b.getX(), b.getY(), 5, 20, b, bremovep);//checks for player bullets hitting shield
            }
            if(b.getY() < 50){//checks if bullet reached end of playing screen
                bremovep.add(b);
            }
        }
        for(Bullets b :eBullets){
            if(b.getRect().intersects(player.getRect())){//if alien bullet hits players
                bremovee.add(b);
                player.loseLive();//lose a life
                loseLifeDisplay = "-1 "+EnemyTimer+" "+player.getX();//info neede to display that player lost a life
                if(player.getNumLives() == 0){//if no more lives
                    gameScreen = "end";
                }
            }
            for(Shields s : shields){//if alien bullet hits shield
                s.shieldHit(b.getX(), b.getY(), 5, 20, b, bremovee);
            }
            if(b.getY() > 550){//if alien bullet reaches end of playing screen
                bremovee.add(b);
            }
        }
        for(Aliens a : enemies){//if alien is offscreen
            if(a.getRect().getX() > 800 || a.getRect().getX() + a.getRect().getWidth() < 0){
                aremove.add(a);
            }
        }
        //removes them from arraylists
        enemies.removeAll(aremove);
        pBullets.removeAll(bremovep);
        eBullets.removeAll(bremovee);
    }

    public void nextLevel(){//when they hit all the aliens
        player.newLife();//adds a life
        newEnemies();
        pBullets.clear();//clears bullets
        eBullets.clear();
        if(enemyMoveTimer > 10){//speeds up rate at which aliens move
            enemyMoveTimer -= 10;
        }
    }

    public void drawGame(Graphics g){
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());//screen background
        player.draw(g);//draws player
        for(Shields s : shields){//draws all the shields
            s.draw(g);
        }
        for(Aliens enemy : enemies){//draws all the aliens
            enemy.draw(g);
        }
        for(Bullets b : pBullets){//draws the bullets
            b.draw(g);
        }
        for(Bullets b : eBullets){
            b.draw(g);
        }
        g.setColor(Color.GREEN);
        g.fillRect(0,50,800,1);//line at the top of screen (but below score, highscore, and lives)
        g.fillRect(0,599,800,1);//draws line at bottom of the screen
        g.setColor(Color.WHITE);
        g.setFont(new Font("Space Invaders Regular", Font.BOLD, 25));//set font
        g.drawString("Score: "+score, 0, 35);
        g.drawString("HighScore: "+highScore, 200, 35);
        if(!ptDisplay.equals(" ")){
            String [] ptInfo = ptDisplay.split(" ");//splits point display into array
            int xCoord = Integer.parseInt(ptInfo[2]);//xCoord of where to display
            if(xCoord > 750) xCoord = 700;//so it displays on screen
            if(xCoord < 0) xCoord = 0;
            g.drawString("<"+ptInfo[0]+">", xCoord, 100);
            int ptTimerEnd = Integer.parseInt(ptInfo[1]) - 30;//so the score of the alien stays for a few seconds
            if(ptTimerEnd < 0){
                ptTimerEnd += 500;
            }
            if(ptTimerEnd == EnemyTimer){//once timer is done resets ptDisplay
                ptDisplay = " ";
            }
        }
        if(!loseLifeDisplay.equals(" ")){
            String [] Info = loseLifeDisplay.split(" ");//splits point display into array
            int xCoord = Integer.parseInt(Info[2]);//xCoord of where to display
            if(xCoord > 750) xCoord = 700;//so it displays on screen
            if(xCoord < 0) xCoord = 0;
            g.setColor(Color.RED);
            g.drawString(Info[0], xCoord, 550);
            int loseLifeDisplayTimerEnd = Integer.parseInt(Info[1]) - 20;//it displays for a few seconds
            if(loseLifeDisplayTimerEnd < 0){
                loseLifeDisplayTimerEnd += 500;
            }
            if(loseLifeDisplayTimerEnd == EnemyTimer){//once timer is done resets loseLifeDisplay
                loseLifeDisplay = " ";
            }
        }
    }

    @Override
    public void paint(Graphics g){
        if(gameScreen.equals("intro")){//if intro screen
            highScore(); // calls highscore
            g.drawImage(introPic,0,0,null); // draws intropic
            g.setColor(Color.WHITE); // sets colour to white
            g.setFont(new Font("Space Invaders Regular", Font.BOLD, 32)); // sets font
            g.drawString("CLICK TO PLAY", 270, 425);
            g.drawString("Highscore: "+highScore, 248, 500);
        }
        else if(gameScreen.equals("game")){//if playing game
            drawGame(g);
        }
        else if(gameScreen.equals("end")){//if end screen
            g.drawImage(endPic,0,0,null);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Space Invaders Regular", Font.BOLD, 25));
            g.drawString("Score: "+score, 50, 300);
            g.drawString("Click to go back to main screen", 50, 500);
            if(score > highScore){
                g.drawString("You got a new high score!!", 50, 400);
                try{//makes file with new highScore
                    PrintWriter out = new PrintWriter(new File("HighScore.txt"));
                    out.print(score);
                    out.close();
                }
                catch(FileNotFoundException ex){
                    System.out.println(ex);
                }
            }
            else{
                g.drawString("Your were "+ (highScore - score) + " away from a new high score", 50, 400);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e){
        repaint();
        if(gameScreen.equals("game")){//only when playing game
            move();
            removeElements();
            for(Shields s : shields){//deletes the pixels in shields that have been hit
                s.deleteRect();
            }
            if(enemies.size() == 0){//if all enemies are gone
                nextLevel();
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e){}
    @Override
    public void mouseEntered(MouseEvent e){}
    @Override
    public void mouseExited(MouseEvent e){}
    @Override
    public void mousePressed(MouseEvent e){
        if(gameScreen.equals("intro")){//when you click during the intro
            gameScreen = "game";
        }
        if(gameScreen.equals("end")){//when you click during the end
            gameScreen = "intro";//brings you back to main screen
            enemies.clear();//clears arraylists
            shields.clear();
            pBullets.clear();
            eBullets.clear();
            player = new Shooter(KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT);//creates new game objects
            newEnemies();
            for(int i = 100; i < 601; i += 150){
                Shields s = new Shields(i, 450);
                shields.add(s);
            }
            EnemyTimer = 51;//resets game variables
            score = 0;
            levelUpSpeed = 0;
            enemyMoveTimer = 50;
            ptDisplay = " ";
            loseLifeDisplay = " ";
        }
    }
    @Override
    public void mouseReleased(MouseEvent e){}

    @Override
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();
        keys[code] = true;
    }
    @Override
    public void keyReleased(KeyEvent e){
        int code = e.getKeyCode();
        keys[code] = false;
    }
    @Override
    public void keyTyped(KeyEvent e){}
}
