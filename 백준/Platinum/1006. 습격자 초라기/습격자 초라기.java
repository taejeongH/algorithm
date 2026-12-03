import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int N, W;
    static int[] arr;
    static int[][] dp;
    static final int INF = 1_000_000_000;
    static int iEnd, jEnd;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());


        for (int tc=0; tc<T; tc++) {
            st = new StringTokenizer(br.readLine());

            N = Integer.parseInt(st.nextToken());
            W = Integer.parseInt(st.nextToken());

            arr = new int[N*2];

            for (int i=1; i<=2; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j=0; j<N; j++) {
                    arr[(i-1)*N+j] = Integer.parseInt(st.nextToken());
                }
            }

            dp = new int[N+1][5];

            boolean top = N > 1 && arr[0] + arr[N-1] <= W;
            boolean bottom = N > 1 && arr[N] + arr[2*N-1] <= W;

            for (int[] d : dp) Arrays.fill(d, -1);
            iEnd = N;
            jEnd = N;
            int ans = dfs(0, 0);

            if (top) {
                for (int[] d : dp) Arrays.fill(d, -1);
                iEnd = N-1;
                jEnd = N;
                ans = Math.min(ans, dfs(1, 0) + 1);
            }

            if (bottom) {
                for (int[] d : dp) Arrays.fill(d, -1);
                iEnd = N;
                jEnd = N-1;
                ans = Math.min(ans, dfs(0, 1) + 1);
            }

            if (top && bottom) {
                for (int[] d : dp) Arrays.fill(d, -1);
                iEnd = N-1;
                jEnd = N-1;
                ans = Math.min(ans, dfs(1, 1) + 2);
            }

            sb.append(ans).append("\n");
        }


        System.out.println(sb);
    }

    static int dfs(int i, int j) {
        if (i == iEnd && j == jEnd) return 0;
        if (Math.abs(j - i) > 2) return INF;
        int diff = j-i+2;
        if (dp[i][diff] != -1) return dp[i][diff];

        int res = INF;
        if (i < iEnd) res = Math.min(dfs(i+1, j)+1, res);
        if (j < jEnd) res = Math.min(dfs(i, j+1)+1, res);

        if (i == j && i < iEnd && j < jEnd) {
            if (arr[i] + arr[N+j] <= W) {
                res = Math.min(dfs(i+1, j+1) + 1, res);
            }
        }

        if (i < iEnd-1 && arr[i]+arr[i+1] <= W) {
            res = Math.min(dfs(i+2, j)+1, res);
        }

        if (j < jEnd-1 && arr[N+j]+arr[N+j+1] <= W) {
            res = Math.min(dfs(i, j+2)+1, res);
        }

        return dp[i][diff] = res;
    }

}