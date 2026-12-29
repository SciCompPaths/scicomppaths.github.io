// DSA Series, Ep 10: Strings in Java (SciCompPaths, @scicomppaths)
// Run: java StringBasics.java
public class StringBasics {

    // 1. Visit every letter: O(n)
    static void printLetters(String s) {
        for (int i = 0; i < s.length(); i++) {
            System.out.println("index " + i + " -> " + s.charAt(i));
        }
    }

    // 2. Slow: every + copies the whole String again, O(n^2) letters written
    static String buildWithPlus(char[] letters) {
        String s = "";
        for (char c : letters) {
            s = s + c;                  // a new String every time
        }
        return s;
    }

    // 3. Fast: one StringBuilder, letters are added at the end, O(n)
    static String buildWithBuilder(char[] letters) {
        StringBuilder sb = new StringBuilder();
        for (char c : letters) {
            sb.append(c);               // the same object every time
        }
        return sb.toString();
    }

    // 4. Change one letter: build a new String
    static String replaceFirst(String s, char c) {
        return c + s.substring(1);
    }

    // 5. Palindrome check with two pointers: O(n) time, O(1) space
    static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    // 6. Same letters? Count each capital letter: O(n) time, O(1) space
    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'A']++;
            count[t.charAt(i) - 'A']--;
        }
        for (int c : count) if (c != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        String s = "CODE";
        System.out.println(s.length());                 // 4
        printLetters(s);                                // C O D E with indexes 0 to 3

        // A String never changes. s = s + "R" makes a new one and moves s to it.
        String old = s;
        s = s + "R";
        System.out.println(old + " " + s);              // CODE CODER

        // Methods return a NEW String. Save it, or it is lost.
        s.toLowerCase();
        System.out.println(s);                          // CODER
        s = s.toLowerCase();
        System.out.println(s);                          // coder

        System.out.println(replaceFirst("CODE", 'M'));  // MODE

        // == asks "the same object?", equals() asks "the same letters?"
        String a = "CODE";
        String b = "CODE";
        String c = new String("CODE");
        System.out.println(a == b);                     // true  (shared from the String pool)
        System.out.println(a == c);                     // false (new makes a separate object)
        System.out.println(a.equals(c));                // true

        char[] letters = {'C', 'O', 'D', 'E', 'R'};
        System.out.println(buildWithPlus(letters));     // CODER (15 letters written)
        System.out.println(buildWithBuilder(letters));  // CODER (5 letters added)

        System.out.println(isPalindrome("LEVEL"));      // true
        System.out.println(isPalindrome("CODE"));       // false

        System.out.println(isAnagram("LISTEN", "SILENT")); // true
        System.out.println(isAnagram("CODE", "MODE"));     // false

        // The reel's question: what does y print?
        String x = "CODE";
        String y = x;
        x = x + "R";
        System.out.println(y);                          // CODE (x moved to the new String, y did not)
    }
}
