import java.io.*;
import java.util.*;

public class Main{

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        List<int[]>[] g = new List[N+1]; for(int i=1; i<=N; i++) g[i] = new ArrayList<>();
        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            g[s].add(new int[] {e, c});
        }

        PriorityQueue<Integer>[] distance = new PriorityQueue[N+1]; for (int i=1; i<=N; i++) distance[i] = new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o1[1] - o2[1]);
        pq.add(new int[] {1, 0});
        distance[1].add(0);
        while(!pq.isEmpty()) {
            int[] now = pq.poll();
            int node = now[0];
            int dis = now[1];

            for (int[] nxt : g[node]) {
                if (distance[nxt[0]].size() < K || distance[nxt[0]].peek() > dis+nxt[1]) {
                    if (distance[nxt[0]].size() == K) distance[nxt[0]].poll();
                    distance[nxt[0]].add(dis+nxt[1]);
                    pq.add(new int[] {nxt[0], dis+nxt[1]});
                }
            }
        }

        for (int i=1; i<=N; i++) {
            if (distance[i].size() < K) sb.append(-1).append("\n");
            else {
                sb.append(distance[i].peek()).append("\n");
            }
        }


        System.out.println(sb);
    }


}