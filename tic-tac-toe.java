import java.util.*;

public class MyClass {
  public static void main(String args[]) {
    
    int count = 0, x, y;
    char [][] board = initBoard(3, 3);
    char p1 = 'X', p2 = 'O';
    
    Scanner Sc = new Scanner(System.in);
    

    while(true){
        displayBoard(board);

        System.out.println("Player 1 box : ");
        x = Sc.nextInt();
        y = Sc.nextInt();
        
        if(board[x][y] == '_')
            board[x][y] = p1;
        
        else{
            System.out.println("Invalid box, try again");
            continue;
        }
        
        count++;
        
        if(gameWon(board, p1, x, y)){
            System.out.println("Congrats !!! P1 won the game");
            break;
        }
        
        if(count == 9){
            System.out.println("Game Draw");
            break;
        }

        displayBoard(board);

        
        System.out.println("Player 2 box : ");
        x = Sc.nextInt();
        y = Sc.nextInt();
        
        if(board[x][y] == '_')
            board[x][y] = p2;
        
        else{
            System.out.println("Invalid box, try again");
            continue;
        }
        
        if(gameWon(board, p2, x, y)){
            System.out.println("Congrats !!! P2 won the game");
            break;
        }
    }
  }
  
  public static char [][] initBoard(int row, int cols){
      char board [][] = new char[row][cols];
      for(char [] arr : board)
          Arrays.fill(arr, '_');
      return board;
  }
  
  public static boolean gameWon(char [][] board, char p, int x, int y){
      
      boolean result = true;
      
      for(int i = 0; i<3; i++){
        if(board[x][i] == p)
            continue;
        else
            result = false;
      }
      
      if(result)
        return result;
    
    result = true;
      
      for(int i = 0; i<3; i++){
        if(board[i][y] == p)
            continue;
        else
            result = false;
      }
      
      if(result)
        return result;
    
      if(x + y != 2 && x != y)
        return result;
        
    result = true;
    
    for(int i = 0; i<3; i++)
        if(board[i][i] == p)
            continue;
        
        else
            result = false;
    
    if(result)
        return result;
    
    result = true;
    
    for(int i = 0; i<3; i++)
        if(board[i][2-i] == p)
            continue;
        
        else
            result = false;
    
    return result;
  }

  public static void displayBoard(char [][] board){
    for(int i = 0; i<3; i++){
      for(int j = 0; j<3; j++)
        System.out.print(board[i][j] + " ");
        
      System.out.println(' ');
    }
      
  }
}
