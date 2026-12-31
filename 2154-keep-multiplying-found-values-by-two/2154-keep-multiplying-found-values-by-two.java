class Solution {
    public int findFinalValue(int[] nums, int original) {
    
    Map<Integer,Integer> map = new HashMap<>();
    for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
    while (map.containsKey(original)) {
            original = original * 2;
        }
     return original;
    }
    }
