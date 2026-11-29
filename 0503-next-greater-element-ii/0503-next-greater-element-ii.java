import java.util.*;

class Solution {
    public int[] nextGreaterElements(int[] nums) {

        int[] nge = new int[nums.length];
        Stack<Integer> helper = new Stack<>();

        int n = nums.length;

        for (int i = 2 * n - 1; i >= 0; i--) {

            int element = nums[i % n];

            while (!helper.isEmpty() && helper.peek() <= element) {
                helper.pop();
            }

            if (i < n) {
                if (helper.isEmpty()) {
                    nge[i] = -1;
                } else {
                    nge[i] = helper.peek();
                }
            }

            helper.push(element);
        }

        return nge;
    }
}