class Solution {
    public int jump(int[] nums) {
        
        int n = nums.length;

        if (n == 1) return 0;

        int jumps = 0;

        int farthest = 0;
        int currMax = 0;

        
        

        for (int i = 0; i < n; i++) {

            farthest = Math.max(farthest, i + nums[i]);

            if (i == currMax) {

                jumps++;
                currMax = farthest;

            }
            
            if (currMax >= n - 1) {

                return jumps;

            }
        }

        return jumps;
        
    }
}
