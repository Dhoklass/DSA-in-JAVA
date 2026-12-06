package PatternPrinting;

public class Bridge {
    static void main(String[] args) {
        int n = 5;
        int nsp = 1;

        for(int i=1; i<=n*2+1; i++){
            System.out.print("* ");
        }

        System.out.println();

        for(int i=1; i<=n; i++){
            for (int j = 1; j <= n+1-i; j++) {
                System.out.print("* ");
            }

            for(int j=1; j<=nsp; j++){
                System.out.print("  ");
            }

            for (int j = 1; j <= n+1-i; j++) {
                System.out.print("* ");
            }

            nsp+=2;
            System.out.println(" ");
        }



    }
}
