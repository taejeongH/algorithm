import java.io.*;
import java.util.*;

public class Main{
    static int[][] capacity;
    static int[][] flow;
    static final int INF = Integer.MAX_VALUE;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        capacity = new int[N*2][N*2];
        flow = new int[N*2][N*2];

        st = new StringTokenizer(br.readLine());
        int S = Integer.parseInt(st.nextToken()) - 1;
        int T = Integer.parseInt(st.nextToken()) - 1 + N;

        for (int i=0; i<N; i++) {
            capacity[i][i+N] = Integer.parseInt(br.readLine());
        }

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken()) - 1;
            int e = Integer.parseInt(st.nextToken()) - 1;
            capacity[s+N][e] = INF;
            capacity[e+N][s] = INF;
        }

        while(true) {
            ArrayDeque<Integer> que = new ArrayDeque<>();
            int[] parent = new int[N*2];
            Arrays.fill(parent, -1);
            que.add(S);
            parent[S] = S;
            while(!que.isEmpty()) {
                int now = que.poll();

                if (now == T) break;

                for (int i=0; i<N*2; i++) {
                    if (parent[i] == -1 && capacity[now][i] - flow[now][i] > 0) {
                        parent[i] = now;
                        que.add(i);
                    }
                }
            }

            if(parent[T] == -1) break;

            int f = INF;
            for (int i=T; i!=S; i=parent[i]) {
                int prev = parent[i];
                f = Math.min(f, capacity[prev][i] - flow[prev][i]);
            }

            for (int i = T; i != S; i = parent[i]) {
                int prev = parent[i];

                flow[prev][i] += f;
                flow[i][prev] -= f;
            }
        }

        ArrayDeque<Integer> que = new ArrayDeque<>();
        que.add(S);
        boolean[] v = new boolean[N*2];
        v[S] = true;
        while(!que.isEmpty()) {
            int now = que.poll();

            for (int i=0; i<N*2; i++) {
                if(v[i]) continue;
                if (capacity[now][i] - flow[now][i] > 0) {
                    v[i] = true;
                    que.add(i);
                }
            }
        }

        for (int i=0; i<N; i++) {
            if (v[i] && !v[i+N]) sb.append(i+1).append(" ");
        }

        System.out.println(sb);
    }



}