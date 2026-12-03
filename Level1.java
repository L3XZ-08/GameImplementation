import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Level1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Level1 extends World

{

    /**
     * Constructor for objects of class Level1.
     * 
     */
    public Level1()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 800, 1);
        showTextWithBigBlackFont("Welcome to Level 1! Eliminate all the Bees!" , 350,75);
        showTextWithBigBlackFont("Press B to throw Grenade." , 450,750);
        prepare();
    }
    public void act(){
        if (getObjects(Bee.class).isEmpty())
        {
            Greenfoot.setWorld(new Level2());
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
        Bendo bendo = new Bendo();
        addObject(bendo,263,271);
        bendo.setLocation(377,277);
        Bee bee = new Bee();
        addObject(bee,587,168);
        Bee bee2 = new Bee();
        addObject(bee2,635,302);
        Bee bee3 = new Bee();
        addObject(bee3,474,406);
        Bee bee4 = new Bee();
        addObject(bee4,229,398);
        Bee bee5 = new Bee();
        addObject(bee5,136,245);
        Bee bee6 = new Bee();
        addObject(bee6,201,107);
        Bee bee7 = new Bee();
        addObject(bee7,389,120);
        bee6.setLocation(222,135);
        bee3.setLocation(1103,617);
        bee2.setLocation(1122,414);
        bee.setLocation(1133,235);
        bee7.setLocation(1143,117);
        bee6.setLocation(1113,334);
        bee5.setLocation(1136,64);
        bee4.setLocation(1192,712);
        bee4.setLocation(1144,719);
        bendo.setLocation(637,884);
        bendo.setLocation(503,474);
        bendo.setLocation(444,784);
        bendo.setLocation(12,399);
        bendo.setLocation(79,409);
        bendo.setLocation(107,406);
        bendo.setLocation(209,404);
        HealthBar healthBar = new HealthBar();
        addObject(healthBar,226,758);
        healthBar.setLocation(228,756);
        Bee bee8 = new Bee();
        addObject(bee8,1129,499);
        bee8.setLocation(1127,537);
        bee3.setLocation(1095,658);
        bee4.setLocation(1165,752);
        bee3.setLocation(1122,711);
        bee8.setLocation(1177,614);
        bee3.setLocation(1070,634);
        bee4.setLocation(1138,741);
        bee2.setLocation(1148,436);
        bee6.setLocation(1046,341);
        bee.setLocation(1095,281);
        bee3.setLocation(991,660);
        removeObject(bee3);
        bee8.setLocation(1123,666);
        bee2.setLocation(1123,410);
        bee6.setLocation(1021,330);
        bee.setLocation(1092,276);
        bee5.setLocation(1132,136);
        healthBar.setLocation(165,748);
        healthBar.setLocation(161,760);
        healthBar.setLocation(160,760);
        healthBar.setLocation(166,756);
        healthBar.setLocation(180,750);
        healthBar.setLocation(172,752);
        removeObject(healthBar);
        Bee bee9 = new Bee();
        addObject(bee9,1029,207);
        Bee bee10 = new Bee();
        addObject(bee10,1117,540);
        Bee bee11 = new Bee();
        addObject(bee11,1068,526);
        bendo.setLocation(149,403);
        bee5.setLocation(1141,54);
        Bee bee12 = new Bee();
        addObject(bee12,1042,104);
        Bee bee13 = new Bee();
        addObject(bee13,1148,235);
        Bee bee14 = new Bee();
        addObject(bee14,1057,430);
        Bee bee15 = new Bee();
        addObject(bee15,1171,584);
        Bee bee16 = new Bee();
        addObject(bee16,1033,711);
    }
}

