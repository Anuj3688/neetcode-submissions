class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer , Integer> values = new HashMap<>();
        for (int i: nums){
            values.put(i, values.getOrDefault(i,0) + 1 );
        }
        PriorityQueue<Integer> qu = new PriorityQueue<>(
            (a,b) -> Integer.compare(values.get(a) , values.get(b) )
        );

        for(int ele: values.keySet()){
            qu.offer(ele);
            if(qu.size()>k){
                qu.poll();
            }
        }
        int[] result = new int[k];
        for(int i=0 ; i< k; i++){
            result[i] = qu.poll();
        }
        return result;
    }
}
