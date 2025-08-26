import java.util.HashSet;

public class HashSetg {
    public static void main(String[] args) {
        int nums[] = {1,2,3,4,5,6,5,66};
        HashSet<Integer> hSet = new HashSet<>();
        for (int i = 0; i< nums.length; i++){
            hSet.add(nums[i]);
        }
        System.out.println(hSet);
    }
}
