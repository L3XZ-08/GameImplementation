import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SplashScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SplashScreen extends World
{
    private GreenfootSound bgMusic = new GreenfootSound("intro.mp3");
    /**
     * Constructor for objects of class SplashScreen.
     * 
     */
    public SplashScreen()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(900, 600, 1); 
        GreenfootImage splash = new GreenfootImage("SplashScreen Image.png");
        setBackground(splash);
        GreenfootImage bg = getBackground();
        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial",true, false, 28));
        bg.drawString("PRESS ENTER TO START", 250, 575);
        bgMusic.playLoop();
    }

    public void  act()

    {
        if ("enter".equals(Greenfoot.getKey()))
        {
            bgMusic.stop();
            Greenfoot.setWorld(new Level1());
        }
    }
}


