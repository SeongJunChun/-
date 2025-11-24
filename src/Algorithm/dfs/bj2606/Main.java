package Algorithm.dfs.bj2606;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static int count = 0;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int k = Integer.parseInt(br.readLine());
        int[][] board = new int[n+1][n+1];
        boolean[] visit = new boolean[n+1];

        putNetwork(br,board,k);
        dfs(board,visit,1);
        System.out.println(count-1);
    }

    private static void putNetwork(BufferedReader br, int[][] board, int k) throws Exception{
        for (int i = 0; i < k; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            board[a][b]=1;
            board[b][a]=1;
        }
    }

    private static void dfs(int[][] board, boolean[] visit, int start){
        if(visit[start]) return;
        visit[start]=true;
        count++;
        for (int i = 1; i < board.length; i++) {
            if(board[start][i]==1){
                dfs(board,visit,i);
            }
        }
    }
}