public class Reverse {
    public static void main(String[] args) {
        String s="madam";
        char a[]=s.toCharArray();
        int i,j;
        boolean pal=true;
        for(i=0,j=a.length-1; i< j;i++,j--){
            if (a[i]!=a[j]){   // palindrome
                pal=false;    // pal
                break;   // pal
            }
            // char t=a[i]; //reverse a string
            // a[i]=a[j];
            // a[j]=t;
        }
        // String rev=new String(a);
        // System.out.println("original"+s);
        // System.out.println(rev);
        System.out.println(pal?"yes":"no");


    }
}
