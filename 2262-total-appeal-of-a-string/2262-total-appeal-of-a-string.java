
class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];

        
        java.util.Arrays.fill(last, -1);

        long total = 0;

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            int index = ch - 'a';

            
            long contribution =
                (long)(i - last[index]) * (n - i);

            total += contribution;

            
            last[index] = i;
        }

        return total;
    }
}
