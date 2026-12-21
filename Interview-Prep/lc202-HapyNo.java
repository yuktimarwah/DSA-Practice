class Solution {

    public int sqDigits(int n) {

        int sum = 0;

        while (n > 0) {

            int d = n % 10;

            sum += d*d;

            n = n / 10;

        }

        return sum;
        
    }
    public boolean isHappy(int n) {

        if (n == 1) return true;

        HashSet<Integer> set = new HashSet<>();
        
        while (n != 1 && !set.contains(n)) {

            if (!set.contains(n)) {
                set.add(n);
            }
            n = sqDigits(n);

        }

        if (n == 1) return true;
        else return false;
    }
}
