public class BasicInputOutputEg {
    public static void main(String[] args) {
        
        int n,a,b,c,d,e,f,h;
        n=1876;
       
        a=n/500;
        n=n%500;
        b=(n)/100;
        n=n%100;
        c=(n)/50;
        n=n%50;
        d=(n)/20;
        n=n%20;
        e=(n)/10;
        n=n%10;
        f=(n)/5;
        n=n%5;
        h=(n)/1;
        System.out.println("500 X "+a+"="+a*500);
        System.out.println("100 X "+b+"="+b*100);
        System.out.println("50 X "+c+"="+c*50);
        System.out.println("20 X "+d+"="+d*20);
        System.out.println("10 X "+e+"="+e*10);
        System.out.println("5 X "+f+"="+f*5);
        System.out.println("1 X "+h+"="+h*1);
        System.out.println("total amt="+a*500+b*100+c*50+d*20+e*10+f*5+h*1);

    }
    
}
