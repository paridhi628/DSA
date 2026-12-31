class Solution {
    public String clearDigits(String s) {
        int n=s.length();
        Stack<Character> st=new Stack<>();
        for(int i=0;i<n;i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else if(Character.isDigit(s.charAt(i))){
                st.pop();
            }
            else {
                st.push(s.charAt(i));
            }
        }
        StringBuilder sb=new StringBuilder();
        while(st.size()>0){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}