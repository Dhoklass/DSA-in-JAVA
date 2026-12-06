class Diamond{
    static void main(String[] args) {
        int n = 5;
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

        nsp = 1;
        nst = 2*n-3;
        for(int i=1; i<=n-1; i++){
            for (int j = 1; j <= nsp ; j++) {   // No of Spaces to be printed
                System.out.print("  ");
            }
            for(int j = 1; j <= nst; j++){      // No of Stars to be printed
                System.out.print("* ");
            }
            nsp++;
            nst-=2;
            System.out.println();
        }

    }
}