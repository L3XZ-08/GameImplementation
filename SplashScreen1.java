import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SplashScreen1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SplashScreen1 extends World
{
    private long startTime;
    /**
     * Constructor for objects of class SplashScreen1.
     * 
     */
    public SplashScreen1()
    {    
        super(900, 600, 1); 
        startTime = System.currentTimeMillis();
        GreenfootImage bg = getBackground();
        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial",true, false, 28));
        bg.drawString("By: Denerlds And Micheal", 535, 585);
        showTextWithBigBlackFont("Game Programming 1", 205,85);
        GreenfootImage pic = new GreenfootImage("vanier.png");
        getBackground().drawImage(pic, 100, 200);
    }
     public void act()
    {
        if (System.currentTimeMillis() - startTime >= 3000)
        {
            Greenfoot.setWorld(new SplashScreen());
        }
    }
     public void showTextWithBigBlackFont(String message,int x, int y){
        GreenfootImage bg = getBackground();
        Font font = new Font(50);
        bg.setFont(font);
        bg.setColor(Color.WHITE);
        bg.drawString(message,x,y);
    }
}
