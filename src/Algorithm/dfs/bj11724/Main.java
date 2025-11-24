package Algorithm.dfs.bj11724;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static int[][] GRAPH;
    public static boolean[] VISIT;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        GRAPH = new int[n+1][n+1];
        VISIT = new boolean[n+1];
        putEdge(br,m);
        System.out.println(searchConnection(n));
    }

    private static void putEdge(BufferedReader br, int m) throws Exception{
        for (int i = 0; i < m; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            GRAPH[a][b]=1;
            GRAPH[b][a]=1;
        }
    }

    private static int searchConnection(int n){
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if(!VISIT[i]){
                count++;
                dfs(i,n);
            }
        }
        return count;
    }
    private static void dfs(int start,int n){
        if(VISIT[start]) return;
        VISIT[start] = true;
        for (int i = 1; i <= n; i++) {
            if(GRAPH[start][i]==1){
                dfs(i,n);
            }
        }
    }

}