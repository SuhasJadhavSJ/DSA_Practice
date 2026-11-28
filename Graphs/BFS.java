package Graphs;

import java.util.*;

public class BFS {
    public static void bfs(int start, ArrayList<ArrayList<Integer>> graph, boolean visited[]){
        Queue<Integer> queue = new ArrayDeque<>();

        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.println(node + " ");

            for(int neightbour : graph.get(node)){
                if (!visited[neightbour]) {
                    visited[neightbour] = true;
                    queue.offer(neightbour);
                }
            }
        }
    }
}
