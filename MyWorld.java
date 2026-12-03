import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 800, 1); 
        
        prepare();
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Bendo bendo = new Bendo();
        addObject(bendo,327,453);
        Bee bee = new Bee();
        addObject(bee,956,401);
        Bee bee2 = new Bee();
        addObject(bee2,1002,414);
        Bee bee3 = new Bee();
        addObject(bee3,995,480);
        Bee bee4 = new Bee();
        addObject(bee4,1049,481);
        Bee bee5 = new Bee();
        addObject(bee5,1057,403);
        GuardBee guardBee = new GuardBee();
        addObject(guardBee,1128,111);
        removeObject(guardBee);
        QueenBee queenBee = new QueenBee();
        addObject(queenBee,1092,436);
    }
}
