
class Solution {
    public int findKthLargest(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of every element
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Traverse from largest value to smallest
        int max = Arrays.stream(nums).max().getAsInt();
        
        int min = Arrays.stream(nums).min().getAsInt();

        for (int i = max; i >= min; i--) {

            if (map.containsKey(i)) {

                k -= map.get(i);

                if (k <= 0) {
                    return i;
                }
            }
        }

        return -1;
    }
}
