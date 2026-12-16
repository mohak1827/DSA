class Solution {
    public String reverseWords(String s) {
        int l = 0;
        int r = 0;
        int n = s.length();
        // StringBuilder sb = new StringBuilder();
        String ans = "";
        while(r < n)
        {
            if(s.charAt(l) == ' ')
            {
                l++;
                r++;
                continue;
            }
            char ch = s.charAt(r);
            if(ch == ' ' && s.charAt(l) != ' ')
            {
                ans = ans.equals("") ? s.substring(l,r): s.substring(l,r) + " " + ans;
                l = r+1;
            }
            r++;
        }
        ans = s.substring(l,r) + " " + ans;
        return ans.trim();
    }
}