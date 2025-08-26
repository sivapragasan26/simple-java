public class Stringbuffer1 {
    public static void main(String[] args) {
        String s="abd%VYY%&#hgd";
        StringBuffer sb=new StringBuffer();
        for(char ch:s.toCharArray()){
            if(ch>='a'&&ch<='z')
            sb.append(ch);
        }   
        String ns=sb.toString();
        System.out.println(s);
        System.out.println(ns);
    }
}
