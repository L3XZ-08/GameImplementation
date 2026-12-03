import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class Grenade here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Grenade extends Actor
{
    private long spawnTime;
    private int speed = 5;
    private int explosionRadius = 150;
    private int damage = 200;
    public Grenade(int rotation) {
        setRotation(rotation);
        spawnTime = System.currentTimeMillis();
    }
    /**
     * Act - do whatever the Grenade wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (speed > 0) {
            move(speed);
        }

        if (System.currentTimeMillis() - spawnTime >= 1000) {
            explode();
        }
    }
    private void explode(){
        List<Bee> targets = getObjectsInRange(explosionRadius, Bee.class);
        
        for (Bee bee : targets) {
            bee.takeDamage(damage);
        }
        List<GuardBee> target = getObjectsInRange(explosionRadius, GuardBee.class);
        
        for (GuardBee guardBee : target) {
            guardBee.takeDamage(damage);
        }
        World world = getWorld();
        world.addObject(new Explosion(), getX(), getY());
        Greenfoot.playSound("explosion.wav");
        getWorld().removeObject(this);
    }
    
}

