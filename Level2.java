import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Level2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Level2 extends World
{

    /**
     * Constructor for objects of class Level2.
     * 
     */
    public Level2()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 800, 1); 
        prepare();
    }
     public void act(){
        if (getObjects(Bee.class).isEmpty()&& getObjects(GuardBee.class).isEmpty())
        {
        Greenfoot.setWorld(new Level3());
        }
         if (getObjects(Bendo.class).isEmpty())
        {
            Greenfoot.setWorld(new GameOver());
        }
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        GuardBee guardBee = new GuardBee();
        addObject(guardBee,1077,393);
        Bendo bendo = new Bendo();
        addObject(bendo,166,431);
        HealthBar healthBar = new HealthBar();
        addObject(healthBar,160,754);
        healthBar.setLocation(261,747);
        healthBar.setLocation(104,740);
        healthBar.setLocation(184,754);
        healthBar.setLocation(184,752);
        healthBar.setLocation(316,744);
        healthBar.setLocation(176,735);
        healthBar.setLocation(229,733);
        healthBar.setLocation(178,744);
        healthBar.setLocation(171,748);
        healthBar.setLocation(258,752);
        healthBar.setLocation(137,739);
        healthBar.setLocation(101,739);
        healthBar.setLocation(179,744);
        healthBar.setLocation(256,747);
        healthBar.setLocation(65,750);
        healthBar.setLocation(213,716);
        healthBar.setLocation(34,754);
        healthBar.setLocation(148,730);
        healthBar.setLocation(162,754);
    }
}
