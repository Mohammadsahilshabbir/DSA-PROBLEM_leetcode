class Solution {
    public int missingMultiple(int[] nums, int k) {
        int n = nums.length;

        for (int i = 1; ; i++) {
            int target = i * k;
            boolean found = false;

            for (int j = 0; j < n; j++) {
                if (nums[j] == target) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return target;
            }
        }
    }
}