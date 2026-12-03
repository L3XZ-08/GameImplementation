import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bendo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bendo extends Actor
{   
    private int gunReloadTime;              
    private int reloadDelayCount;           
    public int health = 100;
    private int damageBee = 20;
    private int invulnTimer = 0;
    private final int INVULN_DURATION = 120; 
    private boolean canThrow = true;
    private long lastThrowTime = 0;
    private final int COOLDOWN = 1000;
    public Bendo()
    {
        GreenfootImage image = getImage();
        image.scale(50, 50);
        gunReloadTime = 5;
        reloadDelayCount = 0;
    }       

    /**
     * Act - do whatever the Bendo wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move();
        aim();
        shoot();
         if (invulnTimer > 0) {
            invulnTimer--;
        }
        checkEnemyDamage();
        checkThrow();
    }
    public void move()
    {
        if (Greenfoot.isKeyDown("W") )
        {
            move(6);
        }
        if (Greenfoot.isKeyDown("S"))
        {
            move(-4);
        }   
    }
    public void aim()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null)
        {
            turnTowards(mouse.getX(), mouse.getY());
        }
    }
    public void shoot()
    {
        if (Greenfoot.mouseClicked(null))
        {
            Bullet bullet = new Bullet();
            getWorld().addObject(bullet, this.getX(), this.getY());
            bullet.setRotation(getRotation());
            Greenfoot.playSound("shot.wav");
        }
    }
    private void checkEnemyDamage() {
        if (invulnTimer == 0 && isTouching(Bee.class)) {
            takeDamage(1);
        }
    }
    public void takeDamage(int damageBee)
    {
        health -= damageBee;
        invulnTimer = INVULN_DURATION;
        if (health <= 0)
        {
            World world = getWorld();
            if (world != null) {
                world.removeObject(this);
            }
        }
    }
    private void checkThrow() {
        if (Greenfoot.isKeyDown("B") && System.currentTimeMillis() - lastThrowTime >= COOLDOWN) {
            if (canThrow) {
                getWorld().addObject(new Grenade(getRotation()), getX(), getY());
                lastThrowTime = System.currentTimeMillis();
                canThrow = false; 
            }
        } else {
            canThrow = true;
        }
    } 
}
