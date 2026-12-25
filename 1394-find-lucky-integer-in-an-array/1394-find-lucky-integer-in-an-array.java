class Solution {
    public int findLucky(int[] arr) {
        int count = 0;
        int largest=-1;
      Map<Integer,Integer> map = new HashMap<>();
    for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
    }
    for (int num1 : arr) {
           if(map.get(num1) == num1){
            largest = Math.max(largest,num1);
           }
}
      return largest;
    }
}