import java.io.*;
import java.util.*;

public class Main{
    static int[][] capacity;
    static int[][] flow;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        capacity = new int[N+M+2][N+M+2];
        flow = new int[N+M+2][N+M+2];
        int S = 0;
        int T = N+M+1;

        st = new StringTokenizer(br.readLine());
        for (int i=1; i<=N; i++) {
            capacity[S][i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i=N+1; i<=N+M; i++) {
            capacity[i][T] = Integer.parseInt(st.nextToken());
        }

        for (int i=N+1; i<=N+M; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=1; j<=N; j++) {
                capacity[j][i] = Integer.parseInt(st.nextToken());
            }
        }

        int ans = 0;
        while (true) {
            int[] parent = new int[N+M+2];
            Arrays.fill(parent, -1);
            ArrayDeque<Integer> que = new ArrayDeque<>();
            que.add(S);
            parent[S] = S;

            while(!que.isEmpty()) {
                int now = que.poll();

                if(now == T) break;

                for (int i=0; i<N+M+2; i++) {
                    if (parent[i] == -1 && capacity[now][i] - flow[now][i] > 0) {
                        parent[i] = now;
                        que.add(i);
                    }
                }
            }
            if (parent[T] == -1) break;

            int f = Integer.MAX_VALUE;

            for (int i = T; i != S; i = parent[i]) {
                int prev = parent[i];
                f = Math.min(f, capacity[prev][i] - flow[prev][i]);
            }
            ans += f;
            for (int i = T; i != S; i=parent[i]) {
                int prev = parent[i];

                flow[prev][i] += f;
                flow[i][prev] -= f;
            }
        }
        System.out.println(ans);
    }



}