class Solution {
    public String countAndSay(int n) {
        if(n == 1)
        {
            return "1";
        }
        String say = countAndSay(n-1);
        StringBuilder res = new StringBuilder();
        int i = 0;
        while(i < say.length())
        {
            char ch = say.charAt(i);
            int cnt = 0;
            while(i < say.length() && say.charAt(i) == ch)
            {
                cnt++;
                i++;
            }
            res.append(cnt);
            res.append(ch);
        }
        return res.toString();
    }
}