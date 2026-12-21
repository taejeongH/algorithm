import java.io.*;
import java.util.*;

public class Main{
    static final int INF = 1_000_000_000;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        List<int[]>[] g = new List[N+1]; for(int i=1; i<=N; i++) g[i] = new ArrayList<>();

        st = new StringTokenizer(br.readLine());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            g[s].add(new int[] {e,c});
            g[e].add(new int[] {s,c});
        }
        int[][] dist = new int[N+1][N];
        for (int i=1; i<=N; i++) Arrays.fill(dist[i], INF);
        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o1[1] - o2[1]);
        dist[S][0] = 0;
        pq.add(new int[] {S, 0, 0});

        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int node = now[0];
            int dis = now[1];
            int cnt = now[2];

            if (dist[node][cnt] < dis) continue;
            if (cnt == N - 1) continue;

            boolean skip = false;
            for (int i = 0; i < cnt; i++) {
                if (dist[node][i] <= dis) {
                    skip = true;
                    break;
                }
            }
            if (skip) continue;


            for (int[] nxt : g[node]) {
                if(dist[nxt[0]][cnt+1]  > dis + nxt[1]) {
                    dist[nxt[0]][cnt+1] = dis+nxt[1];
                    pq.add(new int[] {nxt[0], dis+nxt[1], cnt+1});
                }
            }
        }

        int min = INF;
        for (int i=1; i<N; i++) {
            min = Math.min(min, dist[D][i]);
        }
        sb.append(min).append("\n");

        int tax = 0;
        for (int i=0; i<K; i++) {
            int ans = INF;
            tax += Integer.parseInt(br.readLine());
            for (int j=1; j<N; j++) {
                if (dist[D][j] == INF) continue;
                ans = Math.min(ans, dist[D][j] + j*tax);
            }
            sb.append(ans).append("\n");
        }
        System.out.println(sb);
    }

}