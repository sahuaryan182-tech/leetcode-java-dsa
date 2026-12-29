class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int v = graph.length;
        List<Integer> safe_node = new ArrayList<>();
        int[] vis = new int[v];
        int[] pathVis = new int[v];
        int[] cheak = new int[v];

        for(int i = 0; i<v; i++){
            if(vis[i] == 0){
                dfsCycleSafe(i, vis, pathVis, cheak, graph);
            }
        } 

        for(int i =0; i<v; i++){
            if(cheak[i] == 1){
                safe_node.add(i);
            }
        }
        return safe_node;
    }

    private boolean dfsCycleSafe(int node, int[] vis, int[] pathVis, int[] cheak, int[][] adj){
        vis[node] = 1;
        pathVis[node] = 1;
        cheak[node] = 0;

        for(int adjnode : adj[node]){
            if(vis[adjnode] == 0){
                if(dfsCycleSafe(adjnode, vis, pathVis, cheak, adj) == true){
                    cheak[adjnode]  = 0;
                    return true;
                }


            }
            else if(pathVis[adjnode] == 1){
                cheak[adjnode] = 0;
                return true;
            }
        }

        cheak[node] = 1;
        pathVis[node] = 0;
        return false;
    }
}