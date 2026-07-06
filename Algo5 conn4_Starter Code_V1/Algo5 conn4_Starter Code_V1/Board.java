import java.awt.*;

public class Board
{
    // instance variables - replace the example below with your own
    String[][] spots;
    int openCount;
    int spotWidth;
    int spotHeight;
    
    public Board(int numOfColumns, int numOfRows)
    {
        spots = new String[numOfRows][numOfColumns];
        for(int i = 0; i < spots.length; i++)
        {
            for(int j = 0; j < spots[i].length; j++)
            {
                spots[i][j] = "";
            }
        }
        
        openCount = numOfColumns * numOfRows;
        spotWidth = 800 / numOfColumns;
        spotHeight = 600 / numOfRows;
    }

    public String[][] getSpots()    {   return spots;       }
    public int getSpotWidth()       {   return spotWidth;   }
    public int getSpotHeight()      {   return spotHeight;   }
    public int getNumOfRows()       {   return spots.length;    }
    public int getNumOfColumns()    {   return spots[0].length; }
    public String getSpot(int row, int col) { return spots[row][col]; }
    
    
    public int placeChip(int col, String player)
    {
        int emptyRow = 0;
        for(int i = spots.length - 1; i >=0; i--)
        {
            if( getSpot(i, col).equals(""))
            {
                emptyRow = i;
                break;
            }
        }
        setSpot(emptyRow,col, player);
        return emptyRow;
    }
    
    public int getOpenCount()       
    {
        int openCount = 0;
        for(int i = 0; i < spots.length; i++)
        {
            for(int j = 0; j < spots[i].length; j++)
            {
                if(spots[i][j].equals(""))
                    openCount++;
            }
        }
        return openCount;   
    }
    
    public void setSpot(int i, int j, String val)
    {
        spots[i][j] = val;
    }
    
    public boolean isFull()         
    {
        if(getOpenCount() == 0)
            return true;
        return false;
    }
    
    public void draw(Graphics2D g2d)
    {
        
        g2d.setStroke(new BasicStroke(8));
        g2d.setColor(Color.gray);
        g2d.fillRect(0,0,800,600);
        
        for(int i = 0; i < spots.length; i++)
        {
            for(int j = 0; j < spots[i].length; j++)
            {
                int left =   spotWidth * j;
                int top =    spotHeight * i;
                g2d.setColor(Color.white);
                g2d.drawRect(left, top, spotWidth, spotHeight);
                
                g2d.setColor(Color.black);
                g2d.fillOval(left+10, top+10, spotWidth-20,spotHeight-20);
                
                
                if(! spots[i][j].equals(""))
                {
                    if( spots[i][j].equals("red"))
                    {
                        g2d.setColor(Color.red); 
                    }
                    else if(spots[i][j].equals("blue"))
                    {
                        g2d.setColor(Color.blue);
                    }
                    g2d.fillOval(left+10, top+10, spotWidth-20,spotHeight-20);
                }
            }
        }
        
    }
}
