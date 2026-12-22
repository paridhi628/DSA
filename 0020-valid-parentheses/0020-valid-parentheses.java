
import java.util.Stack;

class Solution {
    static boolean sameStyle(char a, char b) {
        if(a=='(' && b==')') return true;
        if(a=='[' && b==']') return true;
        if(a=='{' && b=='}') return true;
        return false;
    }
    public boolean isValid(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='[') {
                st.push(ch);
            }
            else {
                if(st.isEmpty()) return false;
                char top = st.peek();
                if(sameStyle(top,ch))
                    st.pop();
                else
                    return false;
            }
        }
        return st.isEmpty();
    }
}
