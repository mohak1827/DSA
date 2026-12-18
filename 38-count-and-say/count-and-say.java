class Solution {
    public String countAndSay(int n) {
        if(n == 1)
        {
            return "1";
        }
        String say = countAndSay(n-1);
        String res = "";
        for(int i = 0; i  < say.length(); i++)
        {
            char ch = say.charAt(i);
            int cnt = 0;
            while(i < say.length() && say.charAt(i) == ch)
            {
                cnt++;
                i++;
            }
            res = res + cnt + ch;
            i--;
        }
        return res;
    }
}