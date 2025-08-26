import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        System.out.println((n%5==0 && n%3==0)?"fizz bizz":(n%5==0)?"bizz":(n%3==0)?"fizz":"wierd");
    }
}
