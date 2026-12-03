import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bullet extends Actor
{
    private int damageBull = 15;
    public Bullet()
    {
        GreenfootImage image = getImage();
        image.scale(5, 5);
    }
    
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move(20);
        Bee bee = (Bee)getOneIntersectingObject(Bee.class);
        if (bee != null)
        {
            Greenfoot.playSound("hit.wav");
            bee.takeDamage(damageBull);
            getWorld().removeObject(this);
            Greenfoot.playSound("hit.wav");return;
        }
        GuardBee guardBee = (GuardBee)getOneIntersectingObject(GuardBee.class);
        if (guardBee != null)
        {
            Greenfoot.playSound("hit.wav");
            guardBee.takeDamage(damageBull);
            getWorld().removeObject(this);
            return;
        }
        QueenBee queenBee = (QueenBee)getOneIntersectingObject(QueenBee.class);
        if (queenBee != null)
        {
            Greenfoot.playSound("hit.wav");
            queenBee.takeDamage(damageBull);
            getWorld().removeObject(this);
            return;
        }
         if (isAtEdge()) {
        getWorld().removeObject(this);
        return;
        }
    }
}

