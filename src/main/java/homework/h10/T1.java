package homework.h10;

//base

//https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/submissions/2208041847/
public class T1 {
    public char kthCharacter(int k) {
        StringBuilder word = new StringBuilder("a");

        while (word.length() < k) {
            int length = word.length();

            for (int i = 0; i < length; i++) {
                char letter = word.charAt(i);
                char next = (letter == 'z') ? 'a' : (char) (letter + 1);
                word.append(next);
            }
        }

        return word.charAt(k - 1);
    }
}
