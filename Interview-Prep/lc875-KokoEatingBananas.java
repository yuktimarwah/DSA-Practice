class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int maxPile = piles[0];

        for (int i = 0; i < piles.length; i++) {

            if (maxPile < piles[i]) {

                maxPile = piles[i];

            }

        }

        int ans = 0;

        int l = 1;
        int r = maxPile;

        while (r >= l) {

            int mid = l + (r - l) / 2;

            long totalHrs = 0;

            for (int i = 0; i < piles.length; i++) {

                totalHrs += ( (long) piles[i] + mid - 1) / mid;

            }

            if (totalHrs <= h) {
                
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
