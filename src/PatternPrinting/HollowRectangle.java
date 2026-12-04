package PatternPrinting;

import java.util.*;
public class HollowRectangle {
    static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter no of rows to print * in: ");
        int row = sc.nextInt();

        System.out.print("Enter no of columns to print * in: ");
        int column = sc.nextInt();

        for(int i = 1; i <= row; i++){
            for (int j = 1; j <= column; j++) {
                if(i == 1 || i == row || j == 1|| j == column){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
