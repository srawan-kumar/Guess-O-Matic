
import java.util.*;
import java.util.Random;
public class NumGuessGame{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       Random r = new Random();
       int Secretnumber = r.nextInt(100)+1;
       int attempts = 0;
       int Maxattempts = 10;
       int guess = 0;
       System.out.println("Welcome to the NUMBER GUESSING GAME");
       while(attempts < Maxattempts){
           System.out.println("Enter your guess");
           guess = sc.nextInt();
           attempts++;
           if(guess<Secretnumber){
               System.out.println("Number is greater than your number");
           }
           else if(guess>Secretnumber){
               System.out.println("Number is lesser than your number");
           }
           else if(guess == Secretnumber){
               System.out.println("CONGRATULATIONS ITS CORRECT");
               System.out.println("you guessed the number in " + attempts + "  attempts");
           }
           if (attempts == Maxattempts && guess != Secretnumber  ){
             System.out.println("You've reached the maximum attempts ");
             System.out.println("The number is");
             try{
             for(int i=0;i<10;i++){
                 Thread.sleep(1000);
                 System.out.print(".");
             }
             }
             catch(InterruptedException e){
                 System.out.println("The error was delay");
             }
             System.out.println(Secretnumber);
           }
           
       }
       sc.close();
    }
}