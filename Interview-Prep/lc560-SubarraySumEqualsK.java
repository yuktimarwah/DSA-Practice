class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int currPrefixSum = 0;

        int count = 0;

        for (int i = 0; i < n; i++) {

            currPrefixSum += nums[i];

            count += map.getOrDefault(currPrefixSum - k , 0);

            map.put (currPrefixSum, map.getOrDefault(currPrefixSum, 0) + 1);
        }

        return count;
    }
}
