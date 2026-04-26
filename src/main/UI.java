package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

import object.OBJ_Key;

public class UI {
    GamePanel gp;
    Font ariel_40, ariel_80B;
    BufferedImage KeyImage;
    public Boolean messageOn = false;
    public Boolean gameFinished = false;
    public String message = "";
    int messageCounter = 0;

    double playTime = 0;
    DecimalFormat dformat = new DecimalFormat("#0.00");

    public UI(GamePanel gp) {
        this.gp = gp;
        ariel_40 = new Font("Arial", Font.PLAIN, 40);
        ariel_80B = new Font("Arial", Font.BOLD, 80);
        OBJ_Key key = new OBJ_Key();
        KeyImage = key.image;
    }

    public void showMessage(String text) {
        message = text;
        messageOn = true;
    }
    public void draw(Graphics2D g2){

        if(gameFinished == true){
            g2.setFont(ariel_40);
            g2.setColor(Color.white);

            String text;
            int textLength;
            int x;
            int y;

            text = "Kamu Menang Pleasure NIGGA!!!!";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenHeight / 2 - textLength/3;
            y = gp.screenWidth / 3  - (gp.tileSize*3);
            g2.drawString(text, x, y);

            text = "Waktu Menang Kamu :" + dformat.format(playTime) + "!";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenHeight / 2 - textLength/3;
            y = gp.screenWidth / 3  + (gp.tileSize*4);
            g2.drawString(text, x, y);

            g2.setFont(ariel_80B);
            g2.setColor(Color.yellow);
            text = "Congratulations!";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenHeight / 2 - textLength/3;
            y = gp.screenWidth / 3  + (gp.tileSize*2);
            g2.drawString(text, x, y);

            gp.gameThread = null;
        }
        else{
            g2.setFont(ariel_40);
            g2.setColor(Color.white);
            g2.drawImage(KeyImage, gp.tileSize/2, gp.tileSize/2, gp.tileSize, gp.tileSize,null);
            g2.drawString("x " + gp.player.hasKey, 74, 65);


            //time
            playTime += (double)1/60;
            g2.drawString("Time: " + dformat.format(playTime), gp.tileSize*11, 65);

            //massage
            if(messageOn == true){
                g2.setFont(g2.getFont().deriveFont(30F));
                g2.drawString(message, gp.tileSize/2, gp.tileSize*5);

                messageCounter++;
                if(messageCounter > 120){
                    messageCounter = 0;
                    messageOn = false;
                }
            }
        }
        
    }
}
