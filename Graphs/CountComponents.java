package Graphs;

import java.util.ArrayList;

public class CountComponents {
    public static void dfs(int node, ArrayList<ArrayList<Integer>> graph, boolean[] visited){
        visited[node] = true;
        
        for(int neighbor : graph.get(node)){
            if(!visited[neighbor]){
                dfs(neighbor, graph, visited);
            }
        }
    }

    public static int countComponents(int V, ArrayList<ArrayList<Integer>> graph){
        int count = 0;
        boolean[] visited = new boolean[V];

        for(int i = 0; i<V; i++){
            if(!visited[i]){
                count++;
                dfs(i, graph, visited);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        
    }
}
