class Solution {
    public int shipWithinDays(int[] weights, int days) {
        
        int ans = 0;

        int maxWeight = 0;
        int sum = 0;

        for (int i = 0; i < weights.length; i++) {

            sum += weights[i];

            if (weights[i] > maxWeight) {

                maxWeight = weights[i];

            }
        }

        int l = maxWeight;
        int r = sum;

        while (r >= l) {

            int mid = l + (r - l) / 2;

            int daysRequired = 1;

            int currWgt = 0;

            for (int i = 0; i < weights.length; i++) {

                currWgt += weights[i];

                if (currWgt > mid) {

                    daysRequired++;
                    currWgt = weights[i];
                }
            }

            if (daysRequired <= days) {

                ans = mid;
                r = mid - 1;

            }
            else {

                l = mid + 1;

            }

        }

        return ans;
    }
}
