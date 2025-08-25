
package assignment_6;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Nhap so tu 1-10: ");
        int n = Integer.parseInt(s.next());
        while(n<1 || n>10){
            System.out.print("Nhap sai, nhap lai: ");
            n = Integer.parseInt(s.next());
        }
        System.out.println("Nhap dung, so da nhap: " + n);
    }
}
