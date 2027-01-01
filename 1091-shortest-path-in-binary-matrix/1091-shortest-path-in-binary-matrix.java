class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        if(grid[0][0] != 0) return -1;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{1, 0, 0}); // len , row, col
        grid[0][0] = 1; //Mark visited
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int len = curr[0];
            int row = curr[1];
            int col = curr[2];
            if(row == n-1 && col == n - 1) return len;
            // traverse in 8Th Direction
            for(int dr = -1; dr<= 1; dr++){
                for(int dc = -1; dc<= 1; dc++){
                    int nrow = row + dr;
                    int ncol = col + dc;
                    if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && grid[nrow][ncol] == 0){
                        grid[nrow][ncol] = 1; //mark as visited
                        q.add(new int[]{len + 1, nrow, ncol});
                    }

                }
            }
        }
        return -1;
    }
}