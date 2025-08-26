public class AnagramCheck {

    public static void main(String[] args) {
        String s1="siva";
        String s2="ivas";
        
        int a1[]=new int[26];
        int a2[]=new int[26];
        boolean anagram=true;
        if (s1.length()!=s2.length()) {
            anagram=false;
            
        } 
        else{
            for(char ch:s1.toCharArray()){
                a1[ch-97]++;
                a2[ch-97]++;
            }
        }
        for(int i=0;i<26;i++){
                if(a1[i]!=a2[i]){
                    anagram=false;
                    break;
                }
            }
        
        System.out.println(anagram?"anagram":"not anagram");
    }
}