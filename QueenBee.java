import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class QueenBee here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class QueenBee extends Actor
{
    private int timer = 0;
    public QueenBee(){
        GreenfootImage image = getImage();
        image.scale(100, 100);
    }
    /**
     * Act - do whatever the QueenBee wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        timer++;
        if (timer >= 440) // ~8 seconds at default speed
        {
            getWorld().addObject(new Bee(), getX(), getY());
            getWorld().addObject(new Bee(), getX(), getY());
            getWorld().addObject(new Bee(), getX(), getY());
            getWorld().addObject(new Bee(), getX(), getY());
            timer = 0;
        }
    }
}
