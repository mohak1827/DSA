class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        String[] arr = s.split("\\s+");
        for(int i = arr.length-1; i >= 0; i--)
        {
            String str = arr[i];
            if(!str.equals(""))
            {
                sb.append(str + " ");
            }
        }
        return sb.toString().trim();
    }
}