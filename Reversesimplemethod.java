public class Reversesimplemethod {
    public static void main(String[] args) {
        String s="hello";
        String a="";
        for(char ch:s.toCharArray()){
            // if(ch!='a'&& ch!='e'&&ch!='i'&&ch!='o'&&ch!='u') /to remove vowels
            a=ch+a;
        }
        System.out.println(a);
    }
}
