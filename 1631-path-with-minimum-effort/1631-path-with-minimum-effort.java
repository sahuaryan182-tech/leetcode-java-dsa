class tuple {
    int dis;
    int row;
    int col;
    tuple(int _dis, int _row, int _col){
        this.dis = _dis;
        this.row = _row;
        this.col = _col;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        PriorityQueue<tuple> q = new PriorityQueue<>((x, y) -> (x.dis - y.dis));
        int[][] dist = new int[n][m];
        for(int[] r : dist){
            Arrays.fill(r, (int) 1e9);
        }
        dist[0][0] = 0;
        q.add(new tuple(0 , 0, 0)); //dis, row, col
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        while(!q.isEmpty()){
            tuple cu = q.poll();
            int r = cu.row;
            int c = cu.col;
            int diff = cu.dis;
            if(r == n-1 && c == m-1) return diff;
            for(int i = 0; i<4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];
                // need one min effert among all max Effer
                if(nr >= 0 && nr < n && nc >= 0 && nc < m ){
                    int newEffert = Math.max( Math.abs(heights[r][c] - heights[nr][nc]), diff);
                    if(newEffert < dist[nr][nc]){
                        dist[nr][nc] = newEffert;
                        q.add(new tuple(newEffert, nr, nc));
                    }
                }
            }
        }
        return 0;
    }
}