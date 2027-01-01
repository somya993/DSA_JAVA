class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> elecount = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            elecount.put(nums[i], elecount.getOrDefault(nums[i], 0) + 1);
        }

        int maxFreq = 0;
        int majority = 0;

        for (Map.Entry<Integer, Integer> entry : elecount.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                majority = entry.getKey();
            }
        }

        return majority;
    }
}