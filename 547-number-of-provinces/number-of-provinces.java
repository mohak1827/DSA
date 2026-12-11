class Solution {
    public int findCircleNum(int[][] isConnected) {
        int v = isConnected.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < v; i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < v; i++)
        {
            for(int j = 0; j < v; j++)
            {
                if(isConnected[i][j] == 1 && i != j)
                {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        int cnt = 0;
        boolean[] visited = new boolean[v];
        for(int i = 0; i < v; i++)
        {
            if(!visited[i])
            {
                dfs(i,adj,visited);
                cnt++;
            }
        }
        return cnt;
    }
    public void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited)
    {
        visited[node] = true;
        for(int neigh : adj.get(node))
        {
            if(!visited[neigh])
            {
                visited[neigh] = true;
                dfs(neigh,adj,visited);
            }
        }
    }
}