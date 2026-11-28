package Graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

public class ShortestPath {
    public static int[] bfs(int n, int[][]edges, int source){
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

        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(source);
        dist[source] = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for(int neighbor : graph.get(node)){
                if(dist[neighbor] == -1){
                    dist[neighbor] = dist[node] + 1;
                    queue.offer(node);
                }
            }
        }
        return dist;
    }
}
