class Solution {

    public int fibo(int n, ArrayList<Integer> dp) {
        if (n <= 1)
            return n;

        if (dp.get(n) != -1)
            return dp.get(n);

        int ans = fibo(n - 1 , dp) + fibo(n - 2 , dp);
        
        dp.set(n , ans);
        return ans;
    }

    public int fib(int n) {

        ArrayList<Integer> dp = new ArrayList<>();

           for (int i = 0; i <= n; i++) {
            dp.add(-1);
        }


       return fibo(n, dp);
    }
}