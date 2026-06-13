package main;
import javax.swing.JFrame;


public class Main {

    public static void main(String[] args){
        JFrame game_screen = new JFrame();
        game_screen.setTitle("Code Legends");
        game_screen.setResizable(false);
        game_screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel = new GamePanel();
        game_screen.add(gamePanel);
        game_screen.pack();

        game_screen.setVisible(true);

        gamePanel.startGameThread();
        
    }
    
}
