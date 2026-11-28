package Graphs;

import java.util.ArrayList;

public class PathExists {
    public static boolean isValidPath(int n,int[][]edges, int source, int destination){
        boolean[] visited = new boolean[n];
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i=0; i<n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        dfs(source, graph, visited);

        return visited[destination];
    }
    public static void dfs(int node, ArrayList<ArrayList<Integer>> graph, boolean[] visited){
        visited[node] = true;

        for(int n : graph.get(node)){
            if(!visited[n]){
                dfs(n, graph, visited);
            }
        }
    }
}
