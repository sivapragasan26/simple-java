
 class calc {
    int a,b;
    void set(int x, int y){
        a=x;b=y;
    }
    int add(){return a+b;}
    int mul(){return a*b;}
    
}

public class Classexample {

    public static void main(String[] args) {
        calc c=new calc();
        calc d=new calc();
        c.set(10,20);
        d.set(5, 4);
        System.out.println("added res: "+c.add());
        System.out.println("multiple res: "+d.add());   
    }
}