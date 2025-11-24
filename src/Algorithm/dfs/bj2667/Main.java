package Algorithm.dfs.bj2667;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Main {
    public static int count = 0;
    public static int houseCount=0;
    public static LinkedList<Integer> houseCounts = new LinkedList<>();
    public static int[][] board;
    public static int[] dx = new int[]{-1,0,1,0};
    public static int[] dy = new int[]{0,1,0,-1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        board = new int[n][n];
        putHouses(br,n);
        foundGroup(n);
        System.out.println(count);
        Collections.sort(houseCounts);
        for(int x:houseCounts){
            System.out.println(x);
        }
    }
    private static void putHouses(BufferedReader br,int n) throws Exception{
        for (int i = 0; i < n; i++) {
            board[i]=Arrays.stream(br.readLine().split("")).mapToInt(Integer::parseInt).toArray();
        }
    }

    private static void foundGroup(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(board[i][j]==1){
                    count++;
                    dfs(n,j,i);
                    houseCounts.add(houseCount);
                    houseCount=0;
                }
            }
        }
    }

    private static void dfs(int n,int x,int y){
        if(board[y][x]==0) return;
        houseCount++;
        board[y][x]=0;
        for (int i = 0; i < 4; i++) {
            int nx = dx[i]+x;
            int ny = dy[i]+y;
            if(nx>=0&&ny>=0&&nx<n&&ny<n){
                dfs(n,nx,ny);
            }
        }
    }

}