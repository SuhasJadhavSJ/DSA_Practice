package Graphs;

import java.util.ArrayList;

public class RedundantConnection {
    public static void dfs(int node, ArrayList<ArrayList<Integer>> graph, boolean[] visited){
        visited[node] = true;

        for(int neighbor : graph.get(node)){
            if(!visited[neighbor]){
                dfs(neighbor, graph, visited);
            }
        }
    }
    public static int[] findRedundantConnection(int[][] edges){
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        
        int n = edges.length;

        for(int i=0; i<=n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            boolean[] visited = new boolean[n + 1];

            dfs(u, graph, visited);

            if(visited[v]){
                return edge;
            }

            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        return new int[0];
    }
}
