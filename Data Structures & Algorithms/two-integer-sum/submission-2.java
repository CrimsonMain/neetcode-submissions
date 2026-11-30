class Solution {
    public int[] twoSum(int[] nums, int target) {
    // Create a HashMap to store the numbers and their indices
    HashMap<Integer, Integer> map = new HashMap<>();

    // Iterate through the array
    for (int i = 0; i < nums.length; i++){
        int complement = target - nums[i];
        // Checks if the complement is already in the map
        if (map.containsKey(complement)){
            // If found, return the indicies of the complement and the current number
            return new int[] { map.get(complement), i};
        }

        // Otherwise, add the current number and its index to the map
        map.put(nums[i], i);
    }

    // Return an empty array if no solution is found (this case won't occur)
    return new int[] {};
    }
}
