package PatternPrinting;

import java.util.Scanner;

// This code prints like this
// 1111
// 2222
// 3333 based on no of i is given

public class repititivePattern {
    static void main(String[] args) {
            Scanner sc =  new Scanner(System.in);
            System.out.print("Enter no of rows to print: ");
            int row = sc.nextInt();

            System.out.print("Enter no of columns to print: ");
            int column = sc.nextInt();

            for(int i = 1; i <= row; i++){
                for (int j = 1; j <= column; j++) {
                    System.out.print( i  + " ");
                }
                System.out.println();
            }
        }
    }

