class Solution {

    public int longestConsecutive(int[] nums) {
        if(nums.length==0)return 0;
        List<Integer> dList = Arrays.stream(nums)
            .boxed()
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        int count = 0,
            maxCount = 0;
            System.out.println(dList);
        for (int i = 1; i < dList.size(); i++) {
            if (dList.get(i) - dList.get(i - 1) == 1) {
                count++;
            } else {
                maxCount = Math.max(maxCount, count);
                count = 0;
            }
        }
        return Math.max(maxCount, count)+1;
    }
}
