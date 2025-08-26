
public class Stringsiva {
    public static void main(String[] args) {
        String s1= "abcd^#hscka";
        int c=0;
        for(int i=0;i<s1.length();i++){
            // System.out.println(s1.charAt(i));
            char ch=s1.charAt(i);
            if(ch>=97 && ch<=122 || ch>=65 && ch<=91){
                System.out.println(ch);
                c++;
            }
                
        }
        System.out.println("\nletter count: "+c);
        // String s2= "abcd";
        // String s3=new String("abcd");
        // System.out.println(System.identityHashCode(s1));
        // System.out.println(System.identityHashCode(s2));
        // System.out.println(System.identityHashCode(s3));
        // System.out.println(s1==s2);
        // System.out.println(s1==s3);
        // System.out.println(s1.equals(s2));
        // System.out.println(s1.equals(s3));
        
    }
}
