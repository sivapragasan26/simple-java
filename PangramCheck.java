public class PangramCheck {
    public static void main(String[] args) {
        String s = "The quick brown fox jumps over the lazy dog";
        s = s.toLowerCase();

        int lc[] = new int[26];
        char ch[] = s.toCharArray();
        for (char c : ch) {
            if (c >= 'a' && c <= 'z') {
                lc[c - 97] += 1;
            }
        }
        boolean pangram = true;
        for (int i = 0; i < lc.length; i++) {
            if (lc[i] == 0) { 
                pangram = false;
                break;
            }
        }

        if (pangram) {
            System.out.println("Yes, it is a Pangram!");
        } else {
            System.out.println("No, it is NOT a Pangram.");
        }
    }
}
