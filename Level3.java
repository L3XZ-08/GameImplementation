import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Level3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Level3 extends World
{

    /**
     * Constructor for objects of class Level3.
     * 
     */
    public Level3()
    {    
        super(1200, 800, 1); 
        showTextWithBigBlackFont("Welcome to Level 3! Queen Bee spawns in Bee's every 3 seconds.", 175,75);
        prepare();
    }
     public void act(){
        if (getObjects(Bee.class).isEmpty()&& getObjects(GuardBee.class).isEmpty()&& getObjects(QueenBee.class).isEmpty())
        {
        Greenfoot.setWorld(new GameWorldWon());
        }
         if (getObjects(Bendo.class).isEmpty())
        {
            Greenfoot.setWorld(new GameOver());
        }
    }
     public void showTextWithBigBlackFont(String message,int x, int y){
        GreenfootImage bg = getBackground();
        Font font = new Font(30);
        bg.setFont(font);
        bg.setColor(Color.WHITE);
        bg.drawString(message,x,y);
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Bee bee = new Bee();
        addObject(bee,1132,71);
        GuardBee guardBee = new GuardBee();
        addObject(guardBee,1148,693);
        GuardBee guardBee2 = new GuardBee();
        addObject(guardBee2,1064,59);
        bee.setLocation(999,124);
        guardBee2.setLocation(1136,112);
        bee.setLocation(1010,75);
        Bendo bendo = new Bendo();
        addObject(bendo,149,338);
        QueenBee queenBee = new QueenBee();
        addObject(queenBee,1144,422);
        GuardBee guardBee3 = new GuardBee();
        addObject(guardBee3,1084,348);
        GuardBee guardBee4 = new GuardBee();
        addObject(guardBee4,1100,472);
        Bee bee2 = new Bee();
        addObject(bee2,988,184);
        Bee bee3 = new Bee();
        addObject(bee3,1116,255);
        Bee bee4 = new Bee();
        addObject(bee4,1100,592);
        Bee bee5 = new Bee();
        addObject(bee5,1036,638);
        Bee bee6 = new Bee();
        addObject(bee6,1060,735);
        Bee bee7 = new Bee();
        addObject(bee7,975,400);
        HealthBar healthBar = new HealthBar();
        addObject(healthBar,170,747);
        removeObject(healthBar);
        bendo.setLocation(28,400);
        bendo.setLocation(47,400);
    }
}
