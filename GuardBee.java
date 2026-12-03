import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class GuardBee here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GuardBee extends Actor
{
    private int health = 75; 
    private int damageGuard = 35;
    private int speed = 3;
    private int damageBull = 15;
    public GuardBee()
    {
        GreenfootImage image = getImage();
        image.scale(125, 125);
    }
    /**
     * Act - do whatever the GuardBee wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        attack();
        Bendo bendo = (Bendo)getOneIntersectingObject(Bendo.class);
        if (bendo != null)
        {
            bendo.takeDamage(damageGuard);
        }
    }
    public void takeDamage(int damage)
    {
        health = health - damageBull;
        if (health <= 0)
        {
            getWorld().removeObject(this);
            Greenfoot.playSound("dead.wav");
        }
    }
    public void attack()
    {
        List<Bendo> targets = getWorld().getObjects(Bendo.class);
        if (!targets.isEmpty())
        {
            Actor target = targets.get(0);
            turnTowards(target.getX(), target.getY());
            move(speed);
        }
    }
 }

