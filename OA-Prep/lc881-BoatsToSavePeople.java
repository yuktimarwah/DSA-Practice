class Solution {
    public int numRescueBoats(int[] people, int limit) {
        
        int boats = 0;

        int n = people.length;

        Arrays.sort(people);

        int l = 0;
        int r = n - 1;

        while (r >= l) {

            if (people[l] + people[r] <= limit) {
                boats++;
                r--;
                l++;
            }
            else  {
                boats++;
            
                r--;
            }
        }

        return boats;
    }
}
