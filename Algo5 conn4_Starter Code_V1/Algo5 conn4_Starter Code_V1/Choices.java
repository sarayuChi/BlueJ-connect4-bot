import java.util.*;
public class Choices
{
    //leave this at 5 initially. Once you get alpha-beta pruning to work, you can increase this to 7.
    //It MUST remain an odd number. DO NOT make it 6!!
    public static int maxDepth = 5;
    
    public static boolean humanChoice(Board board, String human, String ai)
    {
        
        if(Mouse.buttonJustPressed)
        {
          
            int col = (int)(Math.floor(Mouse.x/board.getSpotWidth()));
            int row = (int)(Math.floor(Mouse.y/board.getSpotHeight()));
            if(col >=0 && col < board.getSpots()[0].length && 
                row >= 0 && row < board.getSpots().length)
            {
                int emptyRow = -1;
                for(int i = board.getSpots().length - 1; i >=0; i--)
                {
                    if( board.getSpot(i, col).equals(""))
                    {
                        emptyRow = i;
                        break;
                    }
                }
                if(emptyRow != -1)
                {
                    board.setSpot(emptyRow,col, human);
                    return true;
                }
            }
        }

        return false;
    }
    
    public static boolean aiChoice(Board board, String human, String ai)
    {
        //replace this with real code. This just plays in a random location
        int best = Integer.MIN_VALUE;
        int move = 0;
        for(int i = 0; i < board.getNumOfColumns(); i++){
            if(board.getSpot(0,i).equals("")){
                int num = board.placeChip(i,ai);
                int score = minimax(board,0,false,human,ai);
                board.setSpot(num,i,"");
                
                if(score>best){
                    best = score;
                    move = i;
                }
            }
        }
        board.placeChip(move,ai);
        return true;
    }
    
    
    public static int minimax(Board board, 
                              int depth, 
                              boolean compTurn, 
                              String human, 
                              String ai)
    {
        String win = checkWinner(board);
        if(win.equals(ai)){
            return 1000 - depth;
        }
        else if(win.equals(human)){
            return -1000 + depth;
        }
        else if(win.equals("tie")){
            return 0;
        }
        
        if(depth >= maxDepth){
            int score = scoreBoard(board,ai,human);
            if(compTurn){
                return score;
            }
            else{
                return score*-1;
            }
        }
        else if(compTurn){
            int best = Integer.MIN_VALUE;
            
            for(int i = 0; i < board.getNumOfColumns(); i++){
                if(board.getSpot(0,i).equals("")){
                    int num = board.placeChip(i,ai);
                    int score = minimax(board,depth+1,false,human,ai);
                    board.setSpot(num,i,"");
                    
                    if(score>best){
                        best = score;
                        
                    }
                }
            }
            return best;
        }
        else{
            int best = Integer.MAX_VALUE;
            
            for(int i = 0; i < board.getNumOfColumns(); i++){
                if(board.getSpot(0,i).equals("")){
                    int num = board.placeChip(i,human);
                    int score = minimax(board,depth+1,true,human,ai);
                    board.setSpot(num,i,"");
                    
                    if(score<best){
                        best = score;
                        
                    }
                }
            }
            return best;
        }
        
    }
    
    public static String checkWinner(Board b)
    {
        int count = 0;
        String play = "";
        for(int i = 0; i<b.getNumOfRows();i++){
            for(int j = 0; j<b.getNumOfColumns();j++){
                if(b.getSpot(i,j).equals(play) && !b.getSpot(i,j).equals("")){
                    count++;
                }
                else{
                    play = b.getSpot(i,j);
                    count = 1;
                }
                if(count == 4){
                    return play;
                }
            }
            count = 0;
            play = "";
        }
        
        for(int i = 0; i<b.getNumOfColumns();i++){
            for(int j = 0; j<b.getNumOfRows();j++){
                if(b.getSpot(j,i).equals(play) && !b.getSpot(j,i).equals("")){
                    count++;
                }
                else{
                    play = b.getSpot(j,i);
                    count = 1;
                }
                if(count == 4){
                    return play;
                }
            }
            count = 0;
            play = "";
        }
        for (int i = 0; i < b.getNumOfColumns(); i++) { // Starting from each column in the first row
            count = 0;
            play = "";
            for (int j = 0, k = i; j < b.getNumOfRows() && k < b.getNumOfColumns(); j++, k++) {
                if (b.getSpot(j, k).equals(play) && !b.getSpot(j, k).equals("")) {
                    count++;
                } else {
                    play = b.getSpot(j, k);
                    count = 1;
                }
                if (count == 4) return play;
            }
        }
        
        for (int i = 1; i < b.getNumOfRows(); i++) { // Starting from each row in the first column
            count = 0;
            play = "";
            for (int j = i, k = 0; j < b.getNumOfRows() && k < b.getNumOfColumns(); j++, k++) {
                if (b.getSpot(j, k).equals(play) && !b.getSpot(j, k).equals("")) {
                    count++;
                } else {
                    play = b.getSpot(j, k);
                    count = 1;
                }
                if (count == 4) return play;
            }
        }
        
        // Check diagonals in / direction
        for (int i = 0; i < b.getNumOfColumns(); i++) { // Starting from each column in the last row
            count = 0;
            play = "";
            for (int j = 0, k = i; j < b.getNumOfRows() && k >= 0; j++, k--) {
                if (b.getSpot(j, k).equals(play) && !b.getSpot(j, k).equals("")) {
                    count++;
                } else {
                    play = b.getSpot(j, k);
                    count = 1;
                }
                if (count == 4) return play;
            }
        }
        
        for (int i = 1; i < b.getNumOfRows(); i++) { // Starting from each row in the last column
            count = 0;
            play = "";
            for (int j = i, k = b.getNumOfColumns() - 1; j < b.getNumOfRows() && k >= 0; j++, k--) {
                if (b.getSpot(j, k).equals(play) && !b.getSpot(j, k).equals("")) {
                    count++;
                } else {
                    play = b.getSpot(j, k);
                    count = 1;
                }
                if (count == 4) return play;
            }
        }
        if(isFull(b)){
            return "tie";
        }
        
        
        return "";
    }
    public static boolean isFull(Board b){
        int count = 0;
        for(int i = 0; i<b.getNumOfRows();i++){
            for(int j = 0; j<b.getNumOfColumns();j++){
                if(b.getSpot(i,j).equals("")){
                    count++;
                }
            }
        }
        return count == 0;
    }
    
    
    
    public static int scoreBoard(Board b, String player1, String player2)
    {
       int score = 0;
        for(int i = 0; i<b.getNumOfRows();i++){
            for(int j = 0; j<b.getNumOfColumns()-1;j++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i,j+1))){
                    score++;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i,j+1))){
                    score--;
                }
            }
            
        }
        
        for(int j = 0; j<b.getNumOfColumns();j++){
            for(int i = 0; i<b.getNumOfRows()-1;i++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i+1,j))){
                    score++;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i+1,j))){
                    score--;
                }
            }
            
        }
        for(int i = 0; i<b.getNumOfRows()-1;i++){
            for(int j = 0; j<b.getNumOfColumns()-1;j++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i+1,j+1))){
                    score++;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i+1,j+1))){
                    score--;
                }
            }
            
        }
        for(int i = b.getNumOfRows()-1; i>0;i--){
            for(int j = 0; j<b.getNumOfColumns()-1;j++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i-1,j+1))){
                    score++;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i-1,j+1))){
                    score--;
                }
            }
            
        }
        
        //3
        for(int i = 0; i<b.getNumOfRows();i++){
            for(int j = 0; j<b.getNumOfColumns()-2;j++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i,j+1)) && b.getSpot(i,j).equals(b.getSpot(i,j+2))){
                    score+=10;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i,j+1)) && b.getSpot(i,j).equals(b.getSpot(i,j+2))){
                    score-=10;
                }
            }
            
        }
        
        for(int j = 0; j<b.getNumOfColumns();j++){
            for(int i = 0; i<b.getNumOfRows()-2;i++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i+1,j)) && b.getSpot(i,j).equals(b.getSpot(i+2,j))){
                    score+=10;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i+1,j)) && b.getSpot(i,j).equals(b.getSpot(i+2,j))){
                    score-=10;
                }
            }
            
        }
        for(int i = 0; i<b.getNumOfRows()-2;i++){
            for(int j = 0; j<b.getNumOfColumns()-2;j++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i+1,j+1)) && b.getSpot(i,j).equals(b.getSpot(i+2,j+2))){
                    score+=10;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i+1,j+1)) && b.getSpot(i,j).equals(b.getSpot(i+2,j+2))){
                    score-=10;
                }
            }
            
        }
        for(int i = b.getNumOfRows()-1; i>1;i--){
            for(int j = 0; j<b.getNumOfColumns()-2;j++){
                if(b.getSpot(i,j).equals(player1) && b.getSpot(i,j).equals(b.getSpot(i-1,j+1)) && b.getSpot(i,j).equals(b.getSpot(i-2,j+2))){
                    score+=10;
                }
                else if(b.getSpot(i,j).equals(player2) && b.getSpot(i,j).equals(b.getSpot(i-1,j+1)) && b.getSpot(i,j).equals(b.getSpot(i-2,j+2))){
                    score-=10;
                }
            }
            
        }
        
        return score;
    }
    
}