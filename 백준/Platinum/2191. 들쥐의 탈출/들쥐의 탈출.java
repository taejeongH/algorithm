import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int V = Integer.parseInt(st.nextToken());

        int[][] capacity = new int[N+M+2][N+M+2];
        int[][] flow = new int[N+M+2][N+M+2];
        double[][] rat = new double[N][2];
        double[][] tunnel = new double[M][2];

        int start = 0;
        int end = N+M+1;
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            rat[i][0] = Double.parseDouble(st.nextToken());
            rat[i][1] = Double.parseDouble(st.nextToken());
            capacity[start][i+1] = 1;
        }

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            tunnel[i][0] = Double.parseDouble(st.nextToken());
            tunnel[i][1] = Double.parseDouble(st.nextToken());
            capacity[i+N+1][end] = 1;
        }

        for (int i=0; i<N; i++) {
            for (int j=0; j<M; j++) {
                double dx = rat[i][0] - tunnel[j][0];
                double dy = rat[i][1] - tunnel[j][1];

                double dis = Math.sqrt(dx * dx + dy * dy);
                if (V * S >= dis) {
                    capacity[i+1][j+N+1] = 1;
                }
            }
        }
        int ans = 0;
        while(true) {
            int[] parent = new int[N+M+2];
            Arrays.fill(parent, -1);
            ArrayDeque<Integer> que = new ArrayDeque<>();

            que.add(start);
            parent[start] = start;

            while(!que.isEmpty()) {
                int cur = que.poll();
                if (cur == end) break;
                for (int i=0; i<N+M+2; i++) {
                    if (parent[i] != -1 || capacity[cur][i] - flow[cur][i] <= 0) continue;
                    parent[i] = cur;
                    que.add(i);
                }
            }

            if(parent[end] == -1) break;
            ans++;

            for (int i=end; i != start; i=parent[i]) {
                int prev = parent[i];
                flow[prev][i] += 1;
                flow[i][prev] -= 1;
            }
        }
        System.out.println(N - ans);
    }

}