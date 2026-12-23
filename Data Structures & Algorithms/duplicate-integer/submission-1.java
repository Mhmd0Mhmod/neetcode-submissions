class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (hashMap.getOrDefault(nums[i], 0) == 1) {
                return true;
            }
            hashMap.put(nums[i], 1);
        }
        return false;
    }

  
}