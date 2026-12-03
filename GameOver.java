import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameOver here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameOver extends World
{
    private GreenfootSound bgMusic = new GreenfootSound("lostgame.mp3");
    /**
     * Constructor for objects of class GameOver.
     * 
     */
    public GameOver()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 800, 1); 
        showTextWithBigBlackFont("YOU HAVE DIED." , 400,105);
        showTextWithBigBlackFont("Press space to try again" , 300,775);
        prepare();
        bgMusic.playLoop();
    }
    public void showTextWithBigBlackFont(String message,int x, int y){
        GreenfootImage bg = getBackground();
        Font font = new Font(60);
        bg.setFont(font);
        bg.setColor(Color.WHITE);
        bg.drawString(message,x,y);
    }
    public void act(){
        if (Greenfoot.isKeyDown("space"))
        {
            bgMusic.stop();
            Greenfoot.setWorld(new Level1());
        }
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Bendo bendo = new Bendo();
        addObject(bendo,621,432);
        bendo.setLocation(623,435);
        GuardBee guardBee = new GuardBee();
        addObject(guardBee,731,358);
        guardBee.setLocation(716,341);
        GuardBee guardBee2 = new GuardBee();
        addObject(guardBee2,524,356);
        guardBee2.setLocation(516,348);
        GuardBee guardBee3 = new GuardBee();
        addObject(guardBee3,777,508);
        GuardBee guardBee4 = new GuardBee();
        addObject(guardBee4,600,540);
        guardBee4.setLocation(623,552);
        GuardBee guardBee5 = new GuardBee();
        addObject(guardBee5,468,492);
        guardBee5.setLocation(480,478);
        guardBee2.setLocation(566,346);
        guardBee.setLocation(728,314);
        guardBee2.setLocation(539,295);
        guardBee.setLocation(716,328);
        guardBee2.setLocation(560,333);
        guardBee3.setLocation(751,464);
        guardBee2.setLocation(510,328);
        guardBee.setLocation(674,301);
        guardBee3.setLocation(744,406);
        guardBee4.setLocation(652,544);
        guardBee5.setLocation(509,522);
        guardBee5.setLocation(471,491);
        guardBee2.setLocation(521,364);
        guardBee2.setLocation(540,334);
        guardBee5.setLocation(526,504);
        guardBee5.setLocation(522,503);
        guardBee4.setLocation(620,528);
        guardBee4.setLocation(648,512);
        guardBee4.setLocation(676,528);
        guardBee5.setLocation(541,508);
        guardBee5.setLocation(529,492);
        guardBee5.setLocation(516,516);
        guardBee5.setLocation(528,464);
        guardBee5.setLocation(411,560);
        guardBee2.setLocation(394,284);
        guardBee.setLocation(650,246);
        guardBee3.setLocation(834,320);
        guardBee4.setLocation(797,542);
        guardBee.setLocation(657,270);
        guardBee4.setLocation(762,571);
        guardBee3.setLocation(836,318);
        guardBee.setLocation(638,272);
        guardBee2.setLocation(432,300);
        guardBee.setLocation(594,163);
        guardBee2.setLocation(312,238);
        guardBee3.setLocation(872,272);
        guardBee4.setLocation(860,546);
        guardBee5.setLocation(371,605);
        guardBee4.setLocation(814,600);
        guardBee.setLocation(632,179);
        guardBee2.setLocation(355,308);
        guardBee5.setLocation(404,616);
        GuardBee guardBee6 = new GuardBee();
        addObject(guardBee6,637,680);
        guardBee6.setLocation(628,671);
        guardBee5.setLocation(419,613);
        guardBee5.setLocation(400,549);
        guardBee5.setLocation(413,563);
        guardBee5.setLocation(364,557);
    }
}
