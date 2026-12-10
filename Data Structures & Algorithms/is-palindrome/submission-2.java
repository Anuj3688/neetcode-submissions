class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        while(i<=j){
             if (!Character.isLetterOrDigit(s.charAt(i))){
                i++;
                continue;
            }
            if (!Character.isLetterOrDigit(s.charAt(j))){
                j--;
                continue;
            }
            //check if i != ' ' and j != ' '
            if ( Character.toLowerCase(s.charAt(i)) == Character.toLowerCase(s.charAt(j)) ){
                //valid case
                i++;
                j--;
            } else {
                System.out.println(i+" "+j);
                return false;
            }
           
        }
        return true;
    }
}
