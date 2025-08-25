
package assignment_6;

import java.util.Scanner;
public class Ex4 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Nhap chieu cao tam giac: ");
        int h = Integer.parseInt(s.next());
        for(int i=1; i<=h; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
