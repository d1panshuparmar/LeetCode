class Solution {
     public static int bfs(int[][] mat){
        int max = 0;
        int n = mat.length;
        int m = mat[0].length;
        int[] dx = {1,-1,0,0};
        int[] dy = {0,0,-1,1};
        Queue<int[]> q = new ArrayDeque<>();
        int[][] dist = new int[n][m];
        for(int[] nums : dist){
            Arrays.fill(nums, -1);
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(mat[i][j] == 1){
                    dist[i][j] = 0;
                    q.add(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty()){
            int [] x = q.remove();
            int r = x[0];
            int c = x[1];

            for(int k = 0; k < 4; k++){
                int ni = r + dx[k];
                int nj = c + dy[k];
                if(ni >= 0 && nj >= 0 && ni < n && nj < m && dist[ni][nj] == -1){
                    dist[ni][nj] = dist[r][c] + 1;
                    max = Math.max(max, dist[ni][nj]);
                    q.add(new int[]{ni, nj} );
                }
            }
        }
        return max == 0 ? -1 : max;
    }
    public int maxDistance(int[][] grid) {
        return bfs(grid);
    }
}