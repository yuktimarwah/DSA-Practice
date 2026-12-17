class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                
                continue;

            }

            int l = i + 1;
            int r = n - 1;

            while (r > l) {

                int sum = nums[i] + nums[l] + nums[r];

                if (sum == 0) {

                    ArrayList<Integer> subAns = new ArrayList<>();
                    subAns.add(nums[i]);
                    subAns.add(nums[l]);
                    subAns.add(nums[r]);

                    ans.add(subAns);

                    while (r > l && nums[l] == nums[l + 1]) {
                        l++;
                    }

                    while (r > l && nums[r] == nums[r - 1]) {
                        r--;
                    }

                    l++;
                    r--;

                }

                else if (sum < 0) {
                    
                    l++;
                    
                }

                else {

                    r--;


                }
            }
        }

        return ans;
        
    }
}
