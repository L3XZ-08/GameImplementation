import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Bee here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bee extends Actor
{
    private int health = 50;
    private int damageBee = 15;
    private int attackCooldown = 0;
    private int cooldownDuration = 60;
    private int damageBull = 15;
    private int speed = 4;
    /**
     * Act - do whatever the Bee wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        attack();
        if (attackCooldown > 0) {
            attackCooldown--;
        }
        dealDamageToBendo();
    }
    public void takeDamage(int damage)
    {
        health = health - damageBull;
        if (health <= 0)
        {
            getWorld().removeObject(this);
        }
        health -= damage;
        if (health <= 0) {
            getWorld().removeObject(this);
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
    private void dealDamageToBendo()
    {
        if (attackCooldown ==0)
        {
            Bendo bendo = (Bendo) getOneIntersectingObject(Bendo.class);
            if(bendo != null) 
            {
                bendo.takeDamage(damageBee);
                attackCooldown = cooldownDuration;
            }
        }
    }
}
