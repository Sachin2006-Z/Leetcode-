class Solution {
    public String reversePrefix(String word, char ch) {
        Stack<Character> st=new Stack<>();
        StringBuilder r=new StringBuilder();
        int i=0;
        while(i<word.length()){
            st.push(word.charAt(i));
            if(word.charAt(i)==ch) break;
            i++;        
        }
        if(i==word.length()) return word;
        while(!st.isEmpty()){
            r.append(st.pop());
        }
        r.append(word.substring(i+1));
        return r.toString();
    }
}