public class StringPalindrome {
    public static void main(String[] args) {
        String s="madam speaks malayalam very well said dad";
        String words[]=s.split(" ");
        System.out.println(words.length);
        for(String w:words)
        {
            StringBuffer sbuf=new StringBuffer(w);
            sbuf.reverse();
            if(w.equals(sbuf.toString())){
                System.out.println(w);
            }
        }
    }
}
