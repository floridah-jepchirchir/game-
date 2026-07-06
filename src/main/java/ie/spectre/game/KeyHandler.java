package ie.spectre.game;
import java.awt.event.KeyEvent;//This import allows to detect specific keyboard keys.
import java.awt.event.KeyListener;//This import allows the interface used to listen for keyboard input.
public class KeyHandler implements KeyListener{
    //Following are the player movement variables which become true when a key is pressed and false when released.
    public boolean p1Up, p1Down, p1Left, p1Right;//This is the movement for player 1. (WSAD).
    public boolean p2Up, p2Down, p2Left, p2Right;//This is the movement for player 2. (Arrow keys)
    //Following are the Player State Variables.
    //False = human
    //True = ghost
    public boolean player1Ghost = false;//Player 1 starts as a human.
    public boolean player2Ghost = false;//Player 2 starts as a human.
    //Following are the ghost Conversion Actions.
    //These activate when the ghost presses their ability key.
    public boolean p1Convert = false;//Player 1 tries to convert someone.
    public boolean p2Convert = false;//Player 2 tries to convert someone.
    @Override
    
    // The KeyHandler detects which keys are being pressed, and the GamePanel uses that information to move the player
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();//This code gets the key that was pressed.
        //Player 1 Movement (WASD)
        if(code == KeyEvent.VK_W) p1Up = true;// Move player 1 up.
        if(code == KeyEvent.VK_S) p1Down = true;//Move player 1 down.
        if(code == KeyEvent.VK_A) p1Left = true;//Move player 1 left.
        if(code == KeyEvent.VK_D) p1Right = true;//Move player 1 right.
        //Player 2 Movement (Arrow Keys)
        if(code == KeyEvent.VK_UP) p2Up = true;// Move player 2 up.
        if(code == KeyEvent.VK_DOWN) p2Down = true;//Move player 2 down.
        if(code == KeyEvent.VK_LEFT) p2Left = true;//Move player 2 left.
        if(code == KeyEvent.VK_RIGHT) p2Right = true;//Move player 2 right.
        //Following are the codes for player 1's ghost ability.
        //This only works if player 1 is a ghost.
        //Key used: C
        if (code == KeyEvent.VK_C && player1Ghost){
            p1Convert = true;//Attempt to convert another player becomes true.
            System.out.println("Player 1 attempted conversion");
        }
        //Following are the codes for player 2's ghost ability.
        //This only works if player 2 is a ghost.
        //Key used: SHIFT
        if (code == KeyEvent.VK_SHIFT && player2Ghost){
            p2Convert = true;//Attempt to convert another player becomes true.
            System.out.println("Player 2 attempted conversion");
        }
    }
    @Override
    public void keyReleased(KeyEvent e){
        int code = e.getKeyCode();//This code gets the key that was released.
        //Following codes to stop player 1 movement.
        if(code == KeyEvent.VK_W) p1Up = false;
        if(code == KeyEvent.VK_S) p1Down = false;
        if(code == KeyEvent.VK_A) p1Left = false;
        if(code == KeyEvent.VK_D) p1Right = false;
        //Following are the codes to stop player 2 movement.
        if(code == KeyEvent.VK_UP) p2Up = false;
        if(code == KeyEvent.VK_DOWN) p2Down = false;
        if(code == KeyEvent.VK_LEFT) p2Left = false;
        if(code == KeyEvent.VK_RIGHT) p2Right = false;
        //Following reset the ghost conversion keys.
        if(code == KeyEvent.VK_C) p1Convert = false;     // Player 1 stops converting
        if(code == KeyEvent.VK_SHIFT) p2Convert = false; // Player 2 stops converting

    }
    @Override
    public void keyTyped(KeyEvent e) {
        //Not needed yet.
    }
}
