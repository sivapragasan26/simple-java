import java.util.Scanner;

public class Problem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double discount,amt,pamt;
        amt= pamt = discount = 0.0;
        System.out.print("enter amount purchased:");
        amt = sc.nextDouble();
        if (amt>=20000) {
            discount=amt*0.20;
        }
        else if (amt>=5000 && amt<10000){
            discount= amt*0.15;
        }
        else if (amt>=1000 && amt<5000) {
            discount=amt*0.10;
        }
        else{
            discount=amt*0.05;
        }
        pamt = amt-discount;
        System.out.println("purchased amount:"+amt);
        System.out.println("discount amount:"+discount);
        System.out.print("amount payable:"+pamt);
        sc.close();
        }
    }
    

