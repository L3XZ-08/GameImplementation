import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameWorldWon here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorldWon extends World
{
    private GreenfootSound bgMusic = new GreenfootSound("victory.mp3");
    /**
     * Constructor for objects of class GameWorldWon.
     * 
     */
    public GameWorldWon()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 600, 1); 
        showTextWithBigBlackFont("YOU HAVE SAVED THE CITY!!!" , 140,82);
        GreenfootImage bg = getBackground();
        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial",true, false, 28));
        bg.drawString("Press space to go back to main screen", 250, 575);
        bgMusic.playLoop();
    }
    public void showTextWithBigBlackFont(String message,int x, int y){
        GreenfootImage bg = getBackground();
        Font font = new Font(50);
        bg.setFont(font);
        bg.setColor(Color.WHITE);
        bg.drawString(message,x,y);
    }
    public void act(){
        if(Greenfoot.isKeyDown("space")){
            bgMusic.stop();
            Greenfoot.setWorld(new SplashScreen());
        }
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        
    }
}
