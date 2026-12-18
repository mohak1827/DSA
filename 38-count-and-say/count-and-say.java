class Solution {
    public String countAndSay(int n) {
        String res = "1";
        if(n == 1)
        {
            return res;
        }
        StringBuilder sb = new StringBuilder();
        for(int k = 1; k < n; k++)
        {
            int len = res.length();
            for(int i = 0; i < len; i++)
            {
                char ch = res.charAt(i);
                int cnt = 0;
                while(i < len && res.charAt(i) == ch)
                {
                    cnt++;
                    i++;
                }
                sb.append(String.valueOf(cnt));
                sb.append(String.valueOf(ch));
                i--;
            }
            res = sb.toString();
            System.out.println(res);
            sb = new StringBuilder();
        }
        return res;
    }
}