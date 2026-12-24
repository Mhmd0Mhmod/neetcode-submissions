
class Solution {

    public int[] productExceptSelf(int[] nums) {
        int countZero = IntStream.of(nums).reduce(0, (i, e) -> {
            if (e == 0) return i + 1;
            return i;
        });
        if (countZero > 1) {
            return new int[nums.length];
        }
        int product = Arrays.stream(nums)
            .filter(i -> i != 0)
            .reduce(1, (i, e) -> e * i);
        return Arrays.stream(nums)
            .map(e -> {
                if (countZero > 0) return e == 0 ? product : 0;

                return product / e;
            })
            .toArray();
    }
}
