class Solution {
    public int maxArea(int[] height) {
        
        int n = height.length;

        int l = 0;
        int r = n - 1;

        int MaxArea = 0;

        while (r >= l) {

            int len = r - l;

            int b = Math.min(height[l], height[r]);

            int area = len * b;

            MaxArea = Math.max(area, MaxArea);

            if (height[l] < height[r]) {

                l++;

            }
            else {

                r--;

            }
            

        }

        return MaxArea;
    }
}
