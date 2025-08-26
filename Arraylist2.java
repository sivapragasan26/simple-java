import java.util.ArrayList;
import java.util.Arrays;
public class Arraylist2 {
    public static void main(String[] args) {
        int nums[] = {3,4,5,6,1,3,4,6};
        ArrayList<Integer> aList = new ArrayList<>();
        System.out.println(Arrays.toString(nums));
        for (int n :nums){
            if(aList.contains(n) == false)
            {
                aList.add(n);
            }
        }
       int nums1[] = new int[aList.size()];
       for (int i = 0; i < aList.size(); i++){
        nums1[i] = aList.get(i);
       }

       System.out.println(Arrays.toString(nums1));
    }
    
}
