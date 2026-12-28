
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int cover = 0;
        int addRight = -1;

        
        for (int i = 0; i < n; i++) {
            cover += diff[i];

            if (cover > 0 || i <= addRight) {
                continue;
            }

            count++;

            int pos = Math.min(i + 1, n - 1);
            addRight = Math.min(n - 1, pos + 1);
        }

        return count;
    }
}
