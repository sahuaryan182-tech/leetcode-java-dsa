class Solution {
    public boolean isBipartite(int[][] graph) {
        int v = graph.length;
        
        int[]  vis = new int[v];
        
        for(int i = 0; i < v ; i++) vis[i]  = -1;

        for(int i = 0; i<v; i++){
            if(vis[i] == -1){
                if(isColor(i, vis, graph) == false) return false;
            } 
        }
        return true;
    }
    private boolean isColor(int start, int[] vis, int[][] adj){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        vis[start] = 0; // 0 & 1 color & -1 not any color

        while(!q.isEmpty()){
            int node = q.poll();

            for(int j : adj[node]){
                

                if(vis[j] == -1){
                    vis[j] = 1 - vis[node];
                    q.add(j);
                }
                else {
                    if(vis[j] == vis[node]){
                        return false;
                    }
                }
            }
            
        }
        return true;
    }
}