class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // same problem as it Course Schedul-I  they  just reverse the given matrix(prerequisites) order
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        int m = prerequisites.length;
        for(int i= 0; i<m; i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]); //For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.
        }

        // Now Cheak  the Topology sort is DAG or is this DCG
        int v = adj.size();
        int[] indgree = new int[v];
        for(int i =0; i<v; i++){
            for(Integer adjnode : adj.get(i)){
                indgree[adjnode]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i =0; i<v; i++){
            if(indgree[i] == 0){
                q.add(i);
            }
        }

        int[] topo = new int[v];
        int idx = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            topo[idx] = node;
            idx++;

            for(Integer adjnode : adj.get(node)){
                indgree[adjnode]--;
                if(indgree[adjnode] == 0){
                    q.add(adjnode);
                }
            }
        }
        if(idx == v){
            return topo;
        }
        return new int[]{};
    }
}