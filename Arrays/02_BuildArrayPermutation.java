import java.util.Arrays;

class Solution {
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums[i]];
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        int[] a1 = {0, 2, 1, 5, 3, 4};
        int[] result = obj.buildArray(a1);
        System.out.println("Output: " + Arrays.toString(result));
    }
}
