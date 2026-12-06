package PatternPrinting;

public class Pyramid {
    static void main(String[] args) {
        /*
        *         *
        *       * * *
        *     * * * * *
        *   * * * * * * *
        * */

        // MATHEMATICAL SOLUTION
        int n = 5;
        int a = 1;
        for(int i=1; i<=n; i++){
            for (int j = 1; j <= n+1-i ; j++) {
                System.out.print("  ");
            }
            for(int j = 1; j<= 2*i-1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        //OR

        // LOGICAL SOLUTION
        int nsp = n-1, nst = 1;
        for(int i=1; i<=n; i++){
            for (int j = 1; j <= nsp ; j++) {   // No of Spaces to be printed
                System.out.print("  ");
            }
            for(int j = 1; j <= nst; j++){      // No of Stars to be printed
                System.out.print("* ");
            }
            nsp--;
            nst+=2;
            System.out.println();
        }


    }
}
