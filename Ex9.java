
package assignment_6;

import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        int sum=0, i=0;
        do{
            System.out.print("Nhap 1 so(nhap 0 de dung): ");
            n = Integer.parseInt(scanner.next());
            sum+=n;
            if(n!=0){
                i++;
            }
        } while(n!=0);
        System.out.println("Trung binh: " + (double)sum/i);
    }
}
