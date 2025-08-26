import java.util.Scanner;
public class Example {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        int a=n-1;
        double b=a*(0.5);
        double c=(b+(n*350)+(1*3));

   
        System.out.println(c);
        sc.close();



    }   
}
