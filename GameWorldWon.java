import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameWorldWon here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorldWon extends World
{

    /**
     * Constructor for objects of class GameWorldWon.
     * 
     */
    public GameWorldWon()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 800, 1); 
        showTextWithBigBlackFont("YOU HAVE SAVED THE CITY!!!" , 350,105);
        prepare();
    }

    public void showTextWithBigBlackFont(String message,int x, int y){
        GreenfootImage bg = getBackground();
        Font font = new Font(40);
        bg.setFont(font);
        bg.setColor(Color.BLACK);
        bg.drawString(message,x,y);
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        
    }
}
