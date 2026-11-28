import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int[] nge = new int[nums2.length];
        Stack<Integer> helper = new Stack<>();

        // Calculate NGE for nums2
        for (int i = nums2.length - 1; i >= 0; i--) {

            int element = nums2[i];

            while (!helper.isEmpty() && helper.peek() <= element) {
                helper.pop();
            }

            if (helper.isEmpty()) {
                nge[i] = -1;
            } else {
                nge[i] = helper.peek();
            }

            helper.push(element);
        }

        // Find answers for nums1
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {

            for (int j = 0; j < nums2.length; j++) {

                if (nums1[i] == nums2[j]) {
                    ans[i] = nge[j];
                    break;
                }
            }
        }

        return ans;
    }
}