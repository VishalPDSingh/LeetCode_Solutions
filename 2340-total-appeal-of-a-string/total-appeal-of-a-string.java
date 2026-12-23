class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        java.util.Arrays.fill(lastSeen, -1);

        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            long leftChoices = i - lastSeen[idx];
            long rightChoices = n - i;

            totalAppeal += leftChoices * rightChoices;
            lastSeen[idx] = i;
        }

        return totalAppeal;
    }
}