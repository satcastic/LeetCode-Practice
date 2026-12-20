class Solution {
    static final long MOD = 1000000007;

    public long modPow(long base, long exp) {
        long ans = 1;

        while (exp > 0) {

            if (exp % 2 == 1) {
                ans = (ans * base) % MOD;
            }

            base = (base * base) % MOD;

            exp = exp / 2;
        }

        return ans;
    }

    public int countGoodNumbers(long n) {

        long a = modPow(5, (n + 1) / 2);
        long b = modPow(4, n / 2);

        return (int) ((a * b) % MOD);
    }
}