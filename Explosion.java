import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

import java.util.*;
/**
 * Write a description of class Explosion here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Explosion extends Actor
{
    private int timer = 30;  
    public Explosion()
    {
        setImage("explosion.png");
        GreenfootImage image = getImage();
        image.scale(100, 100);
    }
    /**
     * Act - do whatever the Explosion wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        timer--;
        if (timer <= 0)
        {
            getWorld().removeObject(this);
        }
    }
    }

