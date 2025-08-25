
package assignment_6;

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args){
        Scanner height = new Scanner(System.in);
        System.out.print("Nhap chieu cao hcn: ");
        int h = Integer.parseInt(height.next());
        Scanner width = new Scanner(System.in);
        System.out.print("Nhap chieu rong hcn: ");
        int w = Integer.parseInt(width.next());
        for(int i=0; i<h; i++){
            for(int j=0; j<w; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
