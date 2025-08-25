
package assignment_6;

import java.util.Scanner;
public class Ex5 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Nhap so nguyen khong am: ");
        int n = Integer.parseInt(s.next());
        int f=1;
        System.out.print(n + "! = ");
        for(int i=n; i>=1; i--){
            f*=i;
            if(i==1){
                System.out.print(i + " = ");
            } else{
                System.out.print(i + "*");
            }
        }
        System.out.println(f);
    }
}
