package Graphs;

import java.util.LinkedList;
import java.util.Queue;

public class RottenOranges {
    public static int orangeRotting(int[][]grid){
        int m = grid.length;
        int n = grid[0].length;

        int time = 0;
        int fresh = 0;

        Queue<int[]> queue = new LinkedList<>();
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i,j,0});
                }else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }

        int[][] directions = {
            {-1,0},
            {1,0},
            {0,-1},
            {0,1}
        };

        while (!queue.isEmpty()) {
            int current[] = queue.poll();

            int row = current[0];
            int col = current[1];
            int minutes = current[2];

            time = Math.max(time, minutes);

            for(int[] dir : directions){
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if(newRow>=0 && newRow<m && newCol>=0 && newCol<n && grid[newRow][newCol] == 1){
                    grid[newRow][newCol] = 2;
                    fresh--;

                    queue.offer(new int[]{newRow, newCol, minutes+1});
                }
            }
        }
        if(fresh == 0){
            return time;
        }
        return  -1;
    }
}
