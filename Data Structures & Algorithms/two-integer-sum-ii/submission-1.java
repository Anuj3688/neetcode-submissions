class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // use hash map add the element
        Map<Integer , Integer> store = new HashMap<>();
        for(int i=0; i<numbers.length ; i++){
            int find = target-numbers[i];
            if(store.containsKey(find)){
                return new int[]{store.get(find)+1,i+1};
            }
            store.put(numbers[i],i);
        }
        return new int[2];
    }
}
