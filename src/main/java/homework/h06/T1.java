package homework.h06;

import java.util.Arrays;

// base
// https://leetcode.com/problems/reverse-words-in-a-string-iii/
public class T1 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        char[] first = s.toCharArray();
        char[] second = t.toCharArray();

        Arrays.sort(first);
        Arrays.sort(second);

        return Arrays.equals(first, second);
    }
}
