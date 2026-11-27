package Basics;
import java.util.Scanner;
public class ProfitLoss {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inset cp: ");
        double cp = sc.nextDouble();
        System.out.println("Insert sp: ");
        double sp = sc.nextDouble();

        if(sp > cp){ System.out.printf("Profit of %.2f is made \nProfit%%: %.2f", (sp - cp), ((sp-cp)/cp)*100);}
        else if(cp > sp){System.out.printf("Loss of %.2f is made \nLoss%%: %.2f", (cp - sp), ((cp-sp)/cp)*100);}
        else{
            System.out.println("No profit No loss");}
    }
}
