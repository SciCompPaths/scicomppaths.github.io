// DSA Series, Episode 11: Palindrome in Java (SciCompPaths)
// Run it:  javac Palindrome.java   then   java Palindrome

public class Palindrome {

    // The one from the reel: two pointers. Time O(n), extra space O(1).
    static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;          // i on the first letter, j on the last
        while (i < j) {                         // stop when they meet
            if (s.charAt(i) != s.charAt(j))     // one pair is different
                return false;                   // so we stop right here
            i++;
            j--;
        }
        return true;                            // every pair matched
    }

    // The first idea: reverse and compare. Right answer, but it makes a full copy: extra space O(n).
    static boolean byReverse(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }

    // Capital or small does not matter.
    static boolean ignoreCase(String s) {
        return isPalindrome(s.toLowerCase());
    }

    // LeetCode 125: also skip spaces and symbols.
    static boolean validPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            char a = Character.toLowerCase(s.charAt(i));
            char b = Character.toLowerCase(s.charAt(j));
            if (!Character.isLetterOrDigit(a)) i++;
            else if (!Character.isLetterOrDigit(b)) j--;
            else {
                if (a != b) return false;
                i++;
                j--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] words = {"NITIN", "NAMAN", "MALAYALAM", "RIVER", "Nitin", "DEED", "A", ""};
        for (String w : words)
            System.out.println("isPalindrome(\"" + w + "\") = " + isPalindrome(w));

        System.out.println();
        System.out.println("The reel's question: isPalindrome(\"Nitin\") = " + isPalindrome("Nitin"));
        System.out.println("'N' is " + (int) 'N' + " and 'n' is " + (int) 'n' + ", so Java sees two different letters");
        System.out.println("ignoreCase(\"Nitin\") = " + ignoreCase("Nitin"));

        System.out.println();
        System.out.println("byReverse(\"NITIN\") = " + byReverse("NITIN"));
        System.out.println("validPalindrome(\"Never odd or even!\") = " + validPalindrome("Never odd or even!"));
        System.out.println("validPalindrome(\"Java, 2 pointers\") = " + validPalindrome("Java, 2 pointers"));
    }
}
