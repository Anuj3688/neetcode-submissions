class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // use hash map add the element
        int i = 0;
        int j = numbers.length - 1;
        while (i<j){
            int sum = numbers[i]+ numbers[j];
            if (sum == target) return new int[]{i+1,j+1};
            if (sum<target){
                i++;
                continue;
            }
            if (sum>target){
                j--;
                continue;
            }
        }
        return new int[2];
    }
}
