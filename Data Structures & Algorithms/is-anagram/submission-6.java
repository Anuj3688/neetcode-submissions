class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false; //rearly break since length need to be same
        int j = s.length();
        Map<Character, Integer> count = new HashMap<>();
        for (int i=0 ; i<j ; i++){
            count.put(s.charAt(i),count.getOrDefault(s.charAt(i), 0) +1 );
            count.put(t.charAt(i), count.getOrDefault(t.charAt(i), 0)-1);
        }
        for (int val : count.values()){
            if (val != 0 ){
                return false;
            }
        }
        return true;
    }
}
