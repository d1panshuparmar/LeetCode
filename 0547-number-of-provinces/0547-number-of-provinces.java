class Solution {
    public static boolean[] bfs(int x, int[][] connection, boolean [] vis){
        Queue<Integer> q = new LinkedList<>();
        q.add(x);
        vis[x] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            vis[node] = true;
            for(int i = 0; i < connection.length; i++){
                if(connection[node][i] == 1){if(!vis[i]){
                    vis[i] = true;
                    q.add(i);
                }}
            }
        }
        return vis;
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean vis[] = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!vis[i]){
                bfs(i, isConnected, vis);
                count++;
            }
        }
        return count;
    }
}