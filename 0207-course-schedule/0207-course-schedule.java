class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // same for GFG Pre-requisite Tasks Qustion
        
          // Frist Create a Graph and adjency List of that  prerequisites Matrix
          ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
          for(int i= 0; i< numCourses; i++){  //Ex 2 means 0 node and 1 adjency List is add in adj List
            adj.add(new ArrayList<>());
          }
            int m = prerequisites.length;
          for(int i = 0; i<m; i++){
            adj.get(prerequisites[i][0]).add(prerequisites[i][1]); // for Directed Graph
          }


          // Now is this Graph(adj) is Topology DAG if yes then return true, that what our qus is asked for
          int v = adj.size();
          int[] indgree = new int[v];
          for(int i = 0; i<v; i++){
            for(Integer adjnode : adj.get(i)){
                indgree[adjnode]++;
            }
          }

            Queue<Integer> q = new LinkedList<>();
          for(int i = 0; i<v; i++){
            if(indgree[i] == 0){
                q.add(i);
            }
          }
            int cnt = 0;
          while(!q.isEmpty()){
            int node = q.poll();
            cnt++;

          for(Integer adjnode : adj.get(node)){
            indgree[adjnode]--;
            if(indgree[adjnode] == 0){
                q.add(adjnode);
            }
          }
          }

        if(cnt == v){
            return true; // there is cycle
        }

        return false; // if adj length is not qual that topolgy  nodes meas this is DCG(Cyclic not (DAG(Acyclic)))
    }
}