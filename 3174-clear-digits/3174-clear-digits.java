class Solution {
    public String clearDigits(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder r=new StringBuilder();
        int i=0;
        while(i<s.length()){
            if(Character.isDigit(s.charAt(i))) st.pop();
            else st.push(s.charAt(i));
            i++;
        }
        while(!st.isEmpty()){
            r.append(st.peek());
            st.pop();
        } 
        return r.reverse().toString();
    }
}