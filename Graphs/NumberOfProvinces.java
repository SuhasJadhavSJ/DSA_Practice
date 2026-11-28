package Graphs;

public class NumberOfProvinces {
    public static int findProvinces(int[][] isConnected){
        int count = 0;
        int n = isConnected.length;

        boolean[] visited = new boolean[n];

        for(int i=0; i<n; i++){
            if(!visited[i]){
                count++;
                dfs(i,isConnected, visited);
            }
        }
        return count;
    }
    public static void dfs(int node, int[][] isConnected, boolean[] visited){
        visited[node] = true;

        for(int n = 0; n<isConnected.length; n++){
            if(!visited[n] && isConnected[node][n]==1){
                dfs(n, isConnected, visited);
            }
        }
    }
}
