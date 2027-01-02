class Pair{
    int frist;
    int seconed;
    Pair(int _frist, int _seconed){
        this.frist = _frist;
        this.seconed = _seconed;
    }
}
class Solution {
    public int countPaths(int n, int[][] roads) {
        // Create a Graph for this matrix
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i =0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        int m = roads.length;
        for(int i = 0; i<m; i++){
            adj.get(roads[i][0]).add(new Pair(roads[i][1], roads[i][2])); // 0 -> [6, 7] {adjnode, EdgeWeigh}
            adj.get(roads[i][1]).add(new Pair(roads[i][0], roads[i][2])); // for Undirected Graph
        }
        // min-heap on the first value
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        long[] dist = new long[n];
        int[] ways = new int[n];
        pq.add(new long[]{0, 0});   //{dis, node}
        Arrays.fill(dist, (long) Long.MAX_VALUE);
        dist[0] = 0; // marks distance as 0
        ways[0] = 1; // initial mark as  1 Path go far
        int mod = (int)( 1e9 + 7);
        while(!pq.isEmpty()){
            long[] curr = pq.poll();
            int node = (int)curr[1];
            long dis = curr[0];

            for(Pair it : adj.get(node)){
                int adjnode = it.frist;
                int EdgeWeight = it.seconed;
                // this is the frist time i  am comming
                // with this sort distance 
                if(dis + EdgeWeight < dist[adjnode]){
                    dist[adjnode] = dis + EdgeWeight;
                    pq.add(new long[]{dist[adjnode], adjnode});
                    ways[adjnode] = ways[node]; //here we just assing thie value not peerform any operatioon
                }
                // i  would come this path agin because some Reach this Minimal Distance Befor Me
                else if(dis + EdgeWeight == dist[adjnode]){
                    //whenever we use Operation like ->. +  - * / use Mod
                    ways[adjnode] = (ways[adjnode] + ways[node]) % mod;
                }
            }
        }
        return ways[n-1] % mod;

    }
}