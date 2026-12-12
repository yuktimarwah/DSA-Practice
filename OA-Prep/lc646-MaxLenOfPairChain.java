class Solution {
    public int findLongestChain(int[][] pairs) {
        
        int n = pairs.length;

        if (n == 1) return 1;

        Arrays.sort(pairs, (a,b) -> Integer.compare(a[1], b[1]));

        int len = 1;

        int currEnd = pairs[0][1];

        for (int i = 1; i < n; i++) {

            if (currEnd < pairs[i][0]) {

                len++;

                currEnd = pairs[i][1];

            }
        }

        return len;
    }
}
