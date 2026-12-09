
class Solution {
    public int countPrimes(int n) {

        boolean[] isPrime = new boolean[n];

        //Mark all elements from 2 to 9 of array as true first
        for(int i = 2; i < n; i++) {
            isPrime[i] = true;
        }

        for(int i = 2; i * i < n; i++) {

            if(isPrime[i]) {

                // Eliminate all the multiples of i
                for(int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

            //count remaining numbers after eleminating all the multiples
        int count = 0;

        for(int i = 2; i < n; i++) {
            if(isPrime[i]) {
                count++;
            }
        }

        return count;
    }
}
