class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        Queue<int[]> q = new LinkedList<>();

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                boolean onBoard = r == 0 || r == rows-1 || c == 0 || c == cols-1;
                if(onBoard && board[r][c]=='O'){
                    board[r][c] = 'S';
                    q.offer(new int[]{r,c});
                }
            }
        }

        int dirs[][] = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();

            for(int[] dir: dirs){
                int nr = dir[0] + curr[0];
                int nc = dir[1] + curr[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && board[nr][nc] == 'O') {
                    board[nr][nc] = 'S';
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                if(board[r][c] == 'O'){
                    board[r][c] = 'X';
                }else if(board[r][c] == 'S'){
                    board[r][c] = 'O';
                }
            }
        }
    }
}
