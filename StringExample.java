import java.util.Scanner;

public class StringExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter employee number:");
        int empid=sc.nextInt();
        String empname=sc.nextLine();
        sc.nextLine();
        System.out.println("enter basic pay:");
        double basic=sc.nextDouble();
        System.out.println("enter da:");
        double da=sc.nextDouble();
        System.out.println("enter hra:");
        double hra=sc.nextDouble();

        // double salary = basic+da+hra;
        System.out.println("empid:"+empid);
         System.out.println("empname:"+empname);
        System.out.println("basic:"+basic);
        System.out.println("da:"+da);
        System.out.println("hra:"+hra);
        // System.out.println("salary:"+salary);
        sc.close();

    }
    
}
