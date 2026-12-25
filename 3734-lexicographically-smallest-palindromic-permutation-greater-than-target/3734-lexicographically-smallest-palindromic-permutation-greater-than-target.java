
class Solution {

    public String lexPalindromicPermutation(String s, String target) {

        int n = s.length();
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int odd = 0;
        char middle = '#';

        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 == 1) {
                odd++;
                middle = (char) ('a' + i);
            }
        }

        if (odd > 1) return "";

        int h = n / 2;
        int[] count = new int[26];

        for (int i = 0; i < 26; i++) {
            count[i] = freq[i] / 2;
        }

        char[] half = new char[h];

        for (int i = 0; i < h; i++) {

            int t = target.charAt(i) - 'a';

            if (count[t] > 0) {
                half[i] = target.charAt(i);
                count[t]--;
                continue;
            }

           
            int bigger = findGreater(count, t);

            if (bigger != -1) {

                half[i] = (char) ('a' + bigger);
                count[bigger]--;

                fillSmallest(half, i + 1, count);

                return buildPalindrome(half, middle, n);
            }

            
            for (int j = i - 1; j >= 0; j--) {

                count[half[j] - 'a']++;

                int next = findGreater(
                    count, target.charAt(j) - 'a'
                );

                if (next != -1) {

                    half[j] = (char) ('a' + next);
                    count[next]--;

                    fillSmallest(half, j + 1, count);

                    return buildPalindrome(half, middle, n);
                }
            }

            return "";
        }

        
        String candidate = buildPalindrome(half, middle, n);

        if (candidate.compareTo(target) > 0) {
            return candidate;
        }

       
        if (!nextPermutation(half)) {
            return "";
        }

        return buildPalindrome(half, middle, n);
    }

    private int findGreater(int[] count, int t) {

        for (int i = t + 1; i < 26; i++) {
            if (count[i] > 0) {
                return i;
            }
        }

        return -1;
    }

    private void fillSmallest(char[] half, int start, int[] count) {

        int index = start;

        for (int i = 0; i < 26; i++) {

            while (count[i] > 0) {
                half[index++] = (char) ('a' + i);
                count[i]--;
            }
        }
    }

    private String buildPalindrome(char[] half, char middle, int n) {

        StringBuilder result = new StringBuilder();

        result.append(half);

        if (n % 2 == 1) {
            result.append(middle);
        }

        for (int i = half.length - 1; i >= 0; i--) {
            result.append(half[i]);
        }

        return result.toString();
    }

    private boolean nextPermutation(char[] arr) {

        int i = arr.length - 2;

        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        if (i < 0) return false;

        int j = arr.length - 1;

        while (arr[j] <= arr[i]) {
            j--;
        }

        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        int left = i + 1;
        int right = arr.length - 1;

        while (left < right) {

            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return true;
    }
}
