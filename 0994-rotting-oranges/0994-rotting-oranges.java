class Pair{
    int row;
    int col;
    int time;
    Pair(int _row, int _col, int _time){
        this.row = _row;
        this.col = _col;
        this.time = _time;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int cntFresh = 0;
        int n = grid.length;
        int m = grid[0].length;
       Queue<Pair> q = new LinkedList<>();
       int[][] vis = new int[n][m];

       for(int i = 0; i<n; i++){
        for(int j = 0; j<m; j++){
            if(grid[i][j] == 2){
                vis[i][j] = 2;
                q.add(new Pair(i, j, 0));
            }
            else{
                vis[i][j] = 1;
            }


            if(grid[i][j] == 1) cntFresh++;
        }
       }
        int cnt = 0;
        int time = 0;
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};
       while(!q.isEmpty()){
        Pair curr = q.poll();
        int row = curr.row;
        int col = curr.col;
        int t = curr.time;
        time = Math.max(time, t);

        for(int i =0; i<4; i++){
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];


            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && grid[nrow][ncol] == 1 && vis[nrow][ncol] != 2){
                vis[nrow][ncol] = 2;
                q.add(new Pair(nrow, ncol,  t + 1));
                cnt++;
            }
        }


       }
       if(cnt != cntFresh) return -1;
       return time;
    }
}