class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> ansSet = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {

            if (!set.contains(nums1[i])) {
                
                set.add(nums1[i]);

            }
        }

        for (int i = 0; i < nums2.length; i++) {

            if (set.contains(nums2[i])) {

                ansSet.add(nums2[i]);

            }
        }

        int n = ansSet.size();

        int[] ans = new int[n];

        int j = 0;

        for (int a : ansSet) {

            ans[j++] = a;

        }

        return ans;


    }
}

