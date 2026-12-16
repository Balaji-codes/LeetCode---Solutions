class Solution {
    public long[] kthPalindrome(int[] queries, int intLength) {
        long[] result = new long[queries.length];
        
        // Length of the first half (e.g., for length 3 -> 2 digits; for length 4 -> 2 digits)
        int halfLength = (intLength + 1) / 2;
        
        // Smallest and largest possible first halves (no leading zeros allowed)
        long start = (long) Math.pow(10, halfLength - 1);
        long end = (long) Math.pow(10, halfLength) - 1;
        
        for (int i = 0; i < queries.length; i++) {
            long firstHalf = start + queries[i] - 1;
            
            // If the k-th half exceeds the maximum possible digits, it doesn't exist
            if (firstHalf > end) {
                result[i] = -1;
            } else {
                result[i] = buildPalindrome(firstHalf, intLength % 2 == 1);
            }
        }
        
        return result;
    }
    
    private long buildPalindrome(long firstHalf, boolean isOddLength) {
        String left = String.valueOf(firstHalf);
        StringBuilder right = new StringBuilder(left).reverse();
        
        // For odd length (like 101), don't duplicate the middle digit
        if (isOddLength) {
            right.deleteCharAt(0);
        }
        
        return Long.parseLong(left + right.toString());
    }
}