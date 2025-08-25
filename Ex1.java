
package assignment_6;

import java.util.Scanner;

public class Ex1 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = Integer.parseInt(s.next());
        int sum =0;
        for(int i=1; i<=n; i++){
            sum+=i;
        }
        System.out.println("Tong tu 1 den " + n + " la: " + sum);
    }
    
}
