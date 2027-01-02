class Pair{
    int frist;
    int seconed;
    Pair(int _frist, int _seconed){
        this.frist = _frist;
        this.seconed = _seconed;
    }
}
class tuple{
    int stop;
    int node;
    int des;
    tuple(int _stop, int _node, int _des){
        this.stop = _stop;
        this.node = _node;
        this.des = _des;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // craete a grap
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        int m = flights.length;
        for(int i = 0; i<m; i++){
            // 0 -> [1, 100];
            adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
        }

        Queue<tuple> q = new LinkedList<>(); //{stop, node, des}
        q.add(new tuple(0, src, 0)); //initial add
        int[] dis = new int[n];
        Arrays.fill(dis, (int) 1e9);
        dis[src] = 0;
        while(!q.isEmpty()){
            tuple curr = q.poll();
            int stop = curr.stop;
            int node = curr.node;
            int cost = curr.des;

            if(stop > k) continue; //skip that path 
            for(Pair iter : adj.get(node)){
                int adjnode = iter.frist;
                int EdgeWeight = iter.seconed;

                if(cost + EdgeWeight < dis[adjnode] && stop <= k){
                    dis[adjnode] = cost + EdgeWeight;
                    q.add(new tuple(stop + 1, adjnode, dis[adjnode]));
                }
            }
        }

        if(dis[dst] == (int)1e9) return -1;
        return dis[dst];
    }
}