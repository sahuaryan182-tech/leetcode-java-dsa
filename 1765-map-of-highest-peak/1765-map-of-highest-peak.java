class Pair{
    int row;
    int col;
    int steps;
    Pair(int _row, int _col, int _steps){
        this.row = _row;
        this.col = _col;
        this.steps = _steps;
    }
}

class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int n = isWater.length;
        int m = isWater[0].length;

        int[][] vis = new int[n][m];
        int[][] dist = new int[n][m];

        Queue<Pair> q = new LinkedList<>();

        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(isWater[i][j] == 1){
                    vis[i][j] = 1;
                    q.add(new Pair(i, j, 0));
                }
                else{
                    vis[i][j] = 0;
                }
            }
        }

        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};

        while(!q.isEmpty()){
            Pair curr = q.poll();
            int row = curr.row;
            int col = curr.col;
            int steps = curr.steps;
            dist[row][col] = steps;

            for(int i = 0; i<4; i++){
                int nrow = delrow[i] + row;
                int ncol = delcol[i] + col;


                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0){
                    vis[nrow][ncol] = 1;
                    q.add(new Pair(nrow, ncol, steps + 1));
                }
            }
        }
        return dist;
    }
}