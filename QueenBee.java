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
    private int health = 120;
    private int damageBull = 15;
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
        if (timer >= 160)
        {
            getWorld().addObject(new Bee(), getX(), getY());

            timer = 0;
        }
    }
    public void takeDamage(int damageBull)
    {
        health = health - damageBull;
        if (health <= 0)
        {
            getWorld().removeObject(this);
            Greenfoot.playSound("dead.wav");
        }
    }
}
