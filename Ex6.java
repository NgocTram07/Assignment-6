
package assignment_6;

import java.util.Scanner;
public class Ex6 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Nhap so nguyen duong: ");
        int n = Integer.parseInt(s.next());
        int sum=0;
        while(n>0){
            int a;
            a = n%10;
            sum+=a;
            n = n/10;
        }
        System.out.println("Tong cac chu so la: " + sum);
    }
}
