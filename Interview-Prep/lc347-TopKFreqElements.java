class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        int n = nums.length;

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            if (!map.containsKey(nums[i])) {

                map.put(nums[i], 1);

            }
            else {

                map.put(nums[i], map.get(nums[i]) + 1);

            }
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int ele = entry.getKey();
            int freq = entry.getValue();

            maxHeap.add(new int[]{ele, freq});

        }

        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {

            ans[i] = maxHeap.poll()[0];


        }

        return ans;


    }
}
