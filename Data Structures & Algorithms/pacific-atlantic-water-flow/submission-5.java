class Solution {
    private int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int Rows = heights.length, Cols = heights[0].length;
        boolean[][] pac = new boolean[Rows][Cols];
        boolean[][] alt = new boolean[Rows][Cols];

        Queue<int[]> pacQueue = new LinkedList<>();
        Queue<int[]> altQueue = new LinkedList<>();

        for(int r = 0; r < Rows; r++){
            pacQueue.offer(new int[]{r,0});
            altQueue.offer(new int[]{r,Cols-1});
        }

        for(int c = 0; c < Cols; c++){
            pacQueue.offer(new int[]{0,c});
            altQueue.offer(new int[]{Rows-1,c});
        }

        bfs(pacQueue, pac, heights);
        bfs(altQueue, alt, heights);

        List<List<Integer>> res = new ArrayList<>();
        for(int r = 0; r < Rows; r++){
            for(int c = 0; c < Cols; c++){
                if(pac[r][c] && alt[r][c]){
                    res.add(Arrays.asList(r,c));
                }
            }
        }
        return res;
    }

    private void bfs(Queue<int[]> q, boolean[][] ocean, int[][] heights){
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0], c = curr[1];
            ocean[r][c] = true;
            for(int[] dir: directions){
                int nr = r + dir[0], nc = c + dir[1];
                if(nr >= 0 && nr < heights.length && nc >= 0 &&
                    nc < heights[0].length && !ocean[nr][nc] && 
                    heights[nr][nc] >= heights[r][c]){
                        q.add(new int[]{nr, nc});
                    }
            }
        }
    }
}
