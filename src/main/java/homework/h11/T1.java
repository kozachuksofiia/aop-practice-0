package homework.h11;

//base

//https://leetcode.com/problems/missing-number/submissions/2208804059/

public class T1 {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        long sum = (long) n * (n + 1L) / 2;

        for (int num : nums) {
            sum -= num;
        }

        return (int) sum;
    }
}
