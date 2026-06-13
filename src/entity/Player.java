package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity{
    // String name = "";
    // int atk;
    // int maxHP;
    // int currentHP;
    // int def;
    // double critDmg;	
    // double critRate;

    GamePanel gp;
    KeyHandler keyH;
    
    public final int screenX;
    public final int screenY;
    
    public Player(GamePanel gp, KeyHandler keyH) {
        
    	this.gp = gp;
    	this.keyH = keyH;	
    	
    	screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
    	screenY = gp.screenHeight / 2 - (gp.tileSize / 2);
    	
    	solidArea =  new Rectangle(0, 0, gp.tileSize, gp.tileSize);
    	solidArea.x = 3;
    	solidArea.y = 1;
    	solidArea.width = 16;
    	solidArea.height = 16;
    	
    	setDefaultValues();
    	getPlayerImage();
    }
    
    public void setDefaultValues() {
    	
    	worldX = gp.tileSize * 34; 
    	worldY = gp.tileSize * 4;
    	speed = 1;
    	direction = "down";
    }
    
    public void getPlayerImage() {
    	try {
    		
    		up1 = ImageIO.read(getClass().getResourceAsStream("/player/Back_Idle.png"));
    		up2 = ImageIO.read(getClass().getResourceAsStream("/player/Back_StepR.png"));
    		up3 = ImageIO.read(getClass().getResourceAsStream("/player/Back_StepL.png"));
    		down1 = ImageIO.read(getClass().getResourceAsStream("/player/Front_Idle.png"));
    		down2 = ImageIO.read(getClass().getResourceAsStream("/player/Front_StepR.png"));
    		down3 = ImageIO.read(getClass().getResourceAsStream("/player/Front_StepL.png"));
    		left1 = ImageIO.read(getClass().getResourceAsStream("/player/Left_Idle.png"));
    		left2 = ImageIO.read(getClass().getResourceAsStream("/player/Left_StepR.png"));
    		left3 = ImageIO.read(getClass().getResourceAsStream("/player/Left_StepL.png"));
    		right1 = ImageIO.read(getClass().getResourceAsStream("/player/Right_Idle.png"));
    		right2 = ImageIO.read(getClass().getResourceAsStream("/player/Right_StepR.png"));
    		right3 = ImageIO.read(getClass().getResourceAsStream("/player/Right_StepL.png"));
    		
    	}catch(IOException e) {
    		e.printStackTrace();
    	}
    	
    }
    
    public void update() {
    	
    	if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed) {
    		if (keyH.upPressed) {
        		direction = "up";
        		worldY -= speed;
    		}
        	else if (keyH.downPressed) {
        		direction = "down";
        		worldY += speed;
        	}
        	else if (keyH.leftPressed) {
        		direction = "left";
        		worldX -= speed;
        	}
        	else if (keyH.rightPressed) {
        		direction = "right";
        		worldX += speed;
        	}
    		
    		collisionOn = false;
    		gp.cChecker.checkTile(this);;
        	
        	spriteCounter++;
        	if (spriteCounter > 50) {
        		if (spriteNum == 1) {
        			spriteNum = 2;
        		}
        		else if (spriteNum == 2) {
        			spriteNum = 3;
        		}
        		else if (spriteNum == 3) {
        			spriteNum = 1;
        		}
        		spriteCounter = 0;
        	}
    	}
    	else {
    		spriteNum = 1;
    		spriteCounter = 0;
    	}
    }
    
    public void draw(Graphics2D g2) {
    	
    	BufferedImage image = null;
    	
    	switch(direction) {
    	case "up":
    		if (spriteNum == 1) {
    			image = up1;
    		}
    		if (spriteNum == 2) {
    			image = up2;
    		}
    		if (spriteNum == 3) {
    			image = up3;
    		}
    		break;
    	case "down":
    		if (spriteNum == 1) {
    			image = down1;
    		}
    		if (spriteNum == 2) {
    			image = down2;
    		}
    		if (spriteNum == 3) {
    			image = down3;
    		}
    		break;
    	case "left":
    		if (spriteNum == 1) {
    			image = left1;
    		}
    		if (spriteNum == 2) {
    			image = left2;
    		}
    		if (spriteNum == 3) {
    			image = left3;
    		}
    		break;
    	case "right":
    		if (spriteNum == 1) {
    			image = right1;
    		}if (spriteNum == 2) {
    			image = right2;
    		}if (spriteNum == 3) {
    			image = right3;
    		}
    		break;
    	}
    	
    	g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }
}


