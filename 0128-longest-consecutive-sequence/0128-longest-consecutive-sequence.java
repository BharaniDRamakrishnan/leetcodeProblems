class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        int max = 0;
        for (int n : numSet) {
            if (!numSet.contains(n - 1)) {
                int count = 1;
                while (numSet.contains(n + count)) {
                    count++;
                }
                max = Math.max(max,count);
            }
        }

        return max;
    }
}