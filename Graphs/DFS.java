package Graphs;

import java.util.ArrayList;

public class DFS {
    public static void dfs(int node, ArrayList<ArrayList<Integer>> graph, boolean[] visited){
        visited[node] = true;
        // System.out.println(node + " ");
        for(int neighbour : graph.get(node)){
            if(!visited[neighbour]){
                dfs(neighbour, graph,visited);
            }
        }
    }
    public static void main(String[] args) {
        int vertex = 5;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i=0; i<vertex; i++){
            graph.add(new ArrayList<Integer>());
        }

        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(1).add(4);
        graph.get(4).add(1);

        boolean[] visited = new boolean[vertex];

        dfs(0, graph, visited);
    }
}
