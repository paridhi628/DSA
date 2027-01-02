class Solution {
    public int secondHighest(String s) {
      int n=s.length();
      int max=-1,second=-1, k=0;
      char[] ans=new char[n];
      for(int i=0;i<n;i++){
        if(Character.isDigit(s.charAt(i))){
            ans[k++]=s.charAt(i);
        }
      } 
      for(int i=0;i<k;i++){
        int num = ans[i] - '0';

            if(num > max) {
                second = max;
                max = num;
            }
            else if(num < max && num > second) {
                second = num;
            }
        } 
        return second;
    }
}