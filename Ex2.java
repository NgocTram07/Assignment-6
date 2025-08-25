
package assignment_6;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Nhap so tu 2-9: ");
        int n = Integer.parseInt(s.next());
        for(int i=1; i<=10; i++){
            System.out.println(n + "x" + i + " = " + n*i);
        }
    }       
}
