package PatternPrinting;

public class DoublyFlippedTriangle {
    static void main(String[] args) {
        /*
        * Print * * * * *
        *         * * * *
        *           * * *
        *             * *
        *               *
        * */
        int n = 5;
        for(int i = 1; i<=n; i++){
            for(int j=1; j<=i-1; j++) {
                System.out.print("  ");
            }

            for(int j=1; j<=n+1-i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
