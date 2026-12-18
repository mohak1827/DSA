class Solution {
    public int minAddToMakeValid(String s) {
        int cnt = 0;
        Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i = 0; i < n; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(')
            {
                st.push(ch);
            }
            else
            {
                if(st.empty())
                {
                    cnt++;
                }
                else
                {
                    st.pop();
                }
            }
        }
        while(!st.empty())
        {
            cnt++;
            st.pop();
        }
        return cnt;
    }
}