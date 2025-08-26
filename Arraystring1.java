

public class Arraystring1 {
    public static void main(String[] args) {
        String s="aabbcddef";
        int lc[]= new int[26];
        char ch[]=s.toCharArray();
        for(char c:ch ){
            if (c!=' ') lc[c-97]+=1;
        }
        // System.out.println(Arrays.toString(lc)); //to convert array to represnt string in arrays
        for(int i=0;i<lc.length;i++){
            if(lc[i]!=0){ //for unique element lc[i]==1
                char letter=(char)(97+i);
                System.out.println("letters: "+letter+"->count"+lc[i]);
            }
        }
    }
}
