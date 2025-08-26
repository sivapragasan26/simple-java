import java.util.Scanner;

class InnerBankingEx {
    int accno;
    String accname;
    double balance;
    InnerBankingEx()
    {
        System.out.println("empty constructor");
    }
    InnerBankingEx(int no,String name,double bal){
        accno=no;accname=name;balance=bal;
    }
    void createaccount(int no,String name,double bal)
    {
        accno=no;
        accname=name;
        balance=bal;
    }  
    double withdraw(double wamt){
        if (balance>=wamt) {
            System.out.println("insufficient balance");
            return 0;      
        }
        balance-=wamt;
        System.out.println("remaining balance: "+balance);
        return wamt;
    }
    void deposit(double damt){
        balance+=damt;
        System.out.println("remaining balance"+balance);
    }
    void showbalance(){
        System.out.println("balance amt: "+balance);
    }
}
public class BankingEx {
    public static void main(String[] args) {
        // InnerBankingEx ac1=new InnerBankingEx(1001,"ram",100);
        // System.out.println("enter no of accounts to be ccreated:");
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        InnerBankingEx objects[]=new InnerBankingEx[2];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<objects.length;i++)
        {
            objects[i]=new InnerBankingEx();
            System.out.println("enter account no: ");
            int no=sc.nextInt();
            sc.nextLine();
            System.out.println("enter acc name: ");
            String name=sc.nextLine();
            System.out.println("enter acc balance: ");
            double bal=sc.nextDouble();
            objects[i].createaccount(no,name,bal);

        }
        for(int i=0;i<objects.length;i++){
            objects[i].showbalance();
        }
        








        // ac1.createaccount(1001, "ram", 2000);
        // ac1.showbalance();
        // System.out.println("----------------");
        // ac1.deposit(5000);
        // System.out.println("---------------");
        // ac1.withdraw(1000);
        // InnerBankingEx ac2=new InnerBankingEx();
        // ac2.createaccount(1002,"barani" ,3000 );
        // ac2.deposit(5000);
        // ac2.showbalance();

    }
}
