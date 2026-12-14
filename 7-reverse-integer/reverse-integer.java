class Solution {
    public int reverse(int x) {
        int rev = 0;

        for (; x != 0; x /= 10) {
            if (Math.abs(rev) > Integer.MAX_VALUE / 10) return 0;
            rev = rev * 10 + x % 10;
        }

        return rev;
    }
}