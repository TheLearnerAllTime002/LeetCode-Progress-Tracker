class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(char ch : s.toCharArray()){
            if(ch == '('){
                st.push(')');
            } else if(ch == '{'){
                st.push('}');
            } else if(ch == '['){
                st.push(']');
            } else if (st.isEmpty() || st.peek()!= ch){
                return false;
            } else {
                st.pop();
            }
        }

        return st.isEmpty();
    }
}