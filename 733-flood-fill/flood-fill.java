class Solution {
    int r,c;
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int op = image[sr][sc];
        if(op == color)
        {
            return image;
        }
        r = image.length;
        c = image[0].length;
        dfs(sr,sc,op,image,color);
        return image;
    }
    public void dfs(int i, int j, int op, int[][] image, int color)
    {
        if(i < 0 || i >= r || j < 0 || j >= c || image[i][j] != op || image[i][j] == color)
        {
            return;
        }
        image[i][j] = color;
        dfs(i-1,j,op,image,color);
        dfs(i+1,j,op,image,color);
        dfs(i,j-1,op,image,color);
        dfs(i,j+1,op,image,color);
    }
}