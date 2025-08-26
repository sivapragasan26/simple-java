import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        if (n>=0 && n<=9) {
            System.out.println("one digit number:"+n);
            
        }
        else if (n>9 && n<99) {
            System.out.println("Two digit number:"+n);
        }
        else if (n>99 && n<=999) {
            System.out.println("Three digit number:"+n);
        }
        else if (n>999 && n<=9999) {
            System.out.println("Four digit number:"+n);
        }
        else if (n>=4000 || n<0) {
            System.out.println("Invalid number:"+n);
        }
    }
}
