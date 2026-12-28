class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Record ranges illuminated by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        // 2. Build visibility status via prefix sum
        boolean[] visible = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active > 0) {
                visible[i] = true;
            }
        }

        // 3. Greedily cover each uncovered position with a range-1 bulb (covers 3 spots)
        int added = 0;
        int i = 0;
        while (i < n) {
            if (!visible[i]) {
                added++;
                i += 3; // Bulb at i + 1 covers i, i + 1, i + 2
            } else {
                i++;
            }
        }

        return added;
    }
}