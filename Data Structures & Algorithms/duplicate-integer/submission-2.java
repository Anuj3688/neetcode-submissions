class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> duplicateCheck = new HashSet<>();
        for (int i : nums){
            if (!duplicateCheck.add(i)){
                return true;
            }
        }
        return false;
    }
}