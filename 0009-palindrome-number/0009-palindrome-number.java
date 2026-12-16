class Solution {
    public boolean isPalindrome(int x) {
       String y=String.valueOf(x);
       String r="";
       for(int i=y.length()-1;i>=0;i--){
        r+=y.charAt(i);
       }
       if(y.equals(r))
       return(true);
       else
       return(false);
    }
}