package Graphs;

import java.util.ArrayList;

public class CycleExists {
    public static boolean dfs(int node, int parent, ArrayList<ArrayList<Integer>> graph, boolean[] visited){
        visited[node] = true;

        for(int neighbor : graph.get(node)){
            if(!visited[neighbor]){
                if(dfs(neighbor, node, graph, visited)){
                    return true;
                }
            }else if(neighbor != parent){
                return true;
            }
        }
        return false;
    }

    public static boolean hasCycle(int n, int[][] edges){
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        boolean[] visited = new boolean[n];

        for(int i=0; i<n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        for(int i=0; i<n; i++){
            if(!visited[i]){
                if(dfs(i, -1, graph, visited)){
                    return true;
                }
            }
            
        }

        return false;
    }

}
