class Solution {
    public int countPrimes(int n) {
        // Sieve of Eratosthenes
        if(n == 0 || n==1) return 0;
        boolean[] primes = new boolean[n];
        Arrays.fill(primes, true);
        primes[0] = false;
        primes[1] = false;

        for(int i=2; i<=n/i; i++){
            for(int j=i*i; j<n; j+=i){
                primes[j] = false;
            }
        }

        int count = 0;
        for(boolean x: primes){
            if(x) count++;
        }

        return count;
    }
}