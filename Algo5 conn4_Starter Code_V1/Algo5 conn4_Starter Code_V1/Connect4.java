import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Connect4 extends Drawing {

    public static void main(String[] args) {
        Runner.project = new Connect4();
        Runner.project.drawGrid = drawGrid;
        Runner.project.directions = directions;
        Runner.project.windowTitle = windowTitle;
        Runner.main();
    }
    //Change this to false to turn off the grid
    static boolean drawGrid = false;
    //Change the strings in the the array to display your directions for your project
    static String[] directions = {"r to restart",
                                  "space to start"
                                  };
    static String windowTitle = "Connect 4";
    //Global Variables go here
    int width = 7;
    int height = 6;
    Board board = new Board(width,height);
    int w = 800/width;
    int h = 600/height;
    
    String ai = "red";
    String human = "blue";
    String currentPlayer = human;
    String startingPlayer = ai;
    
    String phase = "startup";
                     
    @Override
    public void drawPerFrame(Graphics2D g2d)  
    { 
        if(phase.equals("startup"))
        {
            board = new Board(width,height);
            
            currentPlayer = startingPlayer;            
            phase = "game";
            drawGame(g2d);
        }
        else if(phase.equals("game"))
        {
            if(currentPlayer.equals(human))
            {
                boolean changeTurn = Choices.humanChoice(board, human, ai);
                if(changeTurn)
                    currentPlayer = ai;
            }
            else
            {
                boolean changeTurn = Choices.aiChoice(board, human, ai);
                if(changeTurn)
                    currentPlayer = human;
            }
            drawGame(g2d);
            
            String winner = Winner.checkWinner(board);
            if(! winner.equals(""))
            {
                if(winner.equals("tie"))
                    phase = "tie";
                else if(winner.equals(ai))
                    phase = "ai won";
                else
                    phase = "human won";
                
            }
        }
        else if(phase.equals("human won"))
        {
            drawHumanWon(g2d);
        }
        else if(phase.equals("ai won"))
        {
            drawAIWon(g2d);
        }
        else //tie
        {
            drawTie(g2d);
        }
        if(Keys.r)
        {
            phase = "startup";
        }
    }
    public void drawGame(Graphics2D g2d)
    {
        board.draw(g2d);
        if(currentPlayer.equals(ai))
        {
            g2d.setColor(Color.yellow);
            g2d.setFont(new Font("helvetica", Font.PLAIN, 20));
            g2d.drawString("Computer's Turn, please wait.",300,300);
        }
        else
        {
            g2d.setColor(Color.green);
            g2d.setFont(new Font("helvetica", Font.PLAIN, 20));
            g2d.drawString("Your Turn, choose wisely.",300,30);
        }
    }
    public void drawHumanWon(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setFont(new Font("helvetica", Font.PLAIN, 30));
        g2d.drawString("HUMAN WON",200,200);
    }
    public void drawAIWon(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setFont(new Font("helvetica", Font.PLAIN, 30));
        g2d.drawString("AI WON",200,200);
    }
    public void drawTie(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setFont(new Font("helvetica", Font.PLAIN, 30));
        g2d.drawString("Tie",200,200);
    }
    public void printBoard(String[][] b)
    {
        for(String[] row:b)
        {
            for(String s:row)
                System.out.print(s+" ");
            System.out.println();
        }
            
    }
}






