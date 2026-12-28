class Solution {
    public boolean isBipartite(int[][] graph) {
        int v = graph.length;
        
        int[]  vis = new int[v];
        
        for(int i = 0; i < v ; i++) vis[i]  = -1;

        for(int i = 0; i<v; i++){
            if(vis[i] == -1){
                if(isColorDFS(i, 0, vis, graph) == false){ 
                    return false;
                }
            } 
        }
        return true;
    }
    private boolean isColorDFS(int node, int color, int[] vis, int[][] adj){
       vis[node] = color;

       for( int adjnode : adj[node]){
        if(vis[adjnode] == -1){
            if(isColorDFS(adjnode, 1-color, vis, adj) == false) {
                return false;
            }
        }
        else if(vis[adjnode] == vis[node]){
            return false;
        }
       }
       return true;
    }
}