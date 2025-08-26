import java.util.ArrayList;

public class Arraylistex {
    public static void main(String[] args) {
        ArrayList<Integer> alist=new ArrayList<Integer>();
        alist.add(10);
        alist.add(20);
        alist.add(30);
        alist.add(40);
        System.out.println(alist);
        System.out.println(alist.get(0));
        System.out.println(alist.get(2));
        System.out.println(alist.contains(30));
        System.out.println(alist.remove(2));
        System.out.println(alist.remove(new Integer(2)));
        System.out.println(alist);
    }
}
