import java.util.Random;
import java.util.Scanner;

public class rock_paper_scissor_game {
    public static void main(String[] args) {
        Random rand = new Random (3) ;
        System.out.println("press 0 for rock") ;
        System.out.println("press 1 for scissor");
        System.out.println("press 2 for paper");
        Scanner S = new Scanner(System.in) ;
        int var = 0;
        int flag =0;
        

        int i = 0 ;
        while (i<3) {
            int player = S.nextInt();
            int computer = rand.nextInt(3);
            System.out.println(computer);
            if (computer==player) {
                System.out.println("tie");
            }
            else {
                if ((player==0 && computer ==2 )|| (player==1 && computer ==0) || (player ==2 && computer == 1)) {
                    
                    System.out.println("Sorry ! you lose the round");
                    System.out.println("try again");
                    var = var + 1 ;
                }
                else {
                   
                    System.out.println("congratulations");
                    System.out.println("you win the round");
                    flag = flag +1 ;
                }
                i++ ;
            }
            
        }
        if (flag==var) {
            System.out.println("game is tied");
        }
        else if (var>flag) {
            System.out.println("😢 sorry ! you lose the game");
            
        }
        else    {
            System.out.println("\n 😊 congrats !! you win the game");
        }
    }

    
}

    