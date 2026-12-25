class Solution {
    public static boolean hasDuplicate(int[] nums) {
        Set<Integer> numSet = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toSet());
        return numSet.size() != nums.length;

    }
}