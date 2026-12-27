class Solution {
    public static boolean hasDuplicate(int[] nums) {
        List<Integer> nums2 = new ArrayList<>();
        for (int num : nums) {
            if (nums2.contains(num)) {
                return true;
            }
            nums2.add(num);
        }
        return false;
    }
}