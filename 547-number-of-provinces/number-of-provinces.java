class Solution {
    public int findCircleNum(int[][] isConnected) {
        int v = isConnected.length;
        boolean[] visited = new boolean[v];
        int cnt = 0;
        for(int i = 0; i < v; i++)
        {
            if(!visited[i])
            {
                dfs(i, isConnected, visited);
                cnt++;
            }
        }
        return cnt;
    }
    public void dfs(int node, int[][] isConnected, boolean[] visited)
    {
        visited[node] = true;
        for(int neigh = 0; neigh < isConnected.length; neigh++)
        {
            if(isConnected[node][neigh] == 1 && !visited[neigh])
            {
                visited[neigh] = true;
                dfs(neigh, isConnected, visited);
            }
        }
    }
}