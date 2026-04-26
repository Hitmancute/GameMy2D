package entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
    public int worldX , worldY;
    public int speed;
    public BufferedImage stand1, down1, standup1, up2, left1, left2, right1, right2;
    public String direction; 
    int spriteCounter = 0;
    int spriteNum = 1;
    public Rectangle solidArea;
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;
}
