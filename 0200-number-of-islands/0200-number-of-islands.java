class Pair{
    int frist;
    int seconed;
    Pair(int _frist, int _seconed){
        this.frist = _frist;
        this.seconed = _seconed;
    }
}

class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        int cnt = 0;
        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(vis[row][col] == 0 && grid[row][col] == '1'){
                    bfs(row, col, vis, grid);
                    cnt++;
                }
            }
        }
        return cnt;
    }
    private void bfs(int row, int col, int[][] vis, char[][] grid){
        Queue<Pair> q = new LinkedList<>();
        vis[row][col] = 1;
        q.add(new Pair(row, col));
            int n = grid.length;
            int m = grid[0].length;
        while(!q.isEmpty()){
            Pair curr = q.poll();
            int frist = curr.frist;
            int seconed = curr.seconed;

            int[] delrow = {-1, 0, 1, 0};
            int[] delcol = {0, 1, 0, -1};
            for(int i = 0; i < 4; i++){
                
                    int nrow = delrow[i] + frist;
                    int ncol = delcol[i] + seconed;


                    if(ncol >= 0 && ncol < m && nrow >= 0 && nrow < n && grid[nrow][ncol] == '1' && vis[nrow][ncol] == 0){
                        vis[nrow][ncol] = 1;
                        q.add(new Pair(nrow, ncol));
                    }
                
            }
        }
    }
}