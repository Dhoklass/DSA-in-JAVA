package PatternPrinting;

import java.util.*;
public class starPlus {
    static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter no of rows to print * in: ");
        int row = sc.nextInt();

        System.out.print("Enter no of columns to print * in: ");
        int column = sc.nextInt();

        for(int i = 1; i <= row; i++){
            for (int j = 1; j <= column; j++) {
                if(i == row/2 +1 || j == column/2 +1){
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
