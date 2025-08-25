
package assignment_6;

import java.util.Scanner;
import java.util.*;

public class Ex7 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n=0;
        Random rand = new Random();
        int r = rand.nextInt(100) + 1;
        System.out.println("Computer has created a secret number");
        while(n!=r){
            System.out.print("You guess: ");
            n = s.nextInt();
            if(n>r){
                System.out.println("Your number is higher than the secret number");
            } else if(n<r){
                System.out.println("Your number is lower than the secret number");
            }
        }
        System.out.println("Congratulations! You guessed correctly!");
    }
}
