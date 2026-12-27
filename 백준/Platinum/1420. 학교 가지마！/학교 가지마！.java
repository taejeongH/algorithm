import java.io.*;
import java.util.*;

public class Main{
    static List<Edge>[] graph;
    static final int INF = 1_000_000_000;
    static int[] dx = {1, 0};
    static int[] dy = {0, 1};

    static class Edge {
        int to;
        int capacity;
        int flow;
        Edge reverse;

        Edge(int to, int capacity) {
            this.to = to;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        char[][] map = new char[N][M];
        for (int i=0; i<N; i++) {
            String input = br.readLine();
            for (int j=0; j<M; j++) {
                map[i][j] = input.charAt(j);
            }
        }
        int V = N*M;
        int S = 0;
        int T = 0;
        graph = new ArrayList[V * 2];
        for (int i = 0; i < V * 2; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == '#') continue;

                int in = i * M + j;
                int out = in + V;

                if (map[i][j] == 'K') S = out;
                if (map[i][j] == 'H') T = in;

                addEdge(in, out, 1);

                for (int k = 0; k < 2; k++) {
                    int ny = i + dy[k];
                    int nx = j + dx[k];

                    if (ny < 0 || ny >= N ||nx < 0 || nx >= M ||map[ny][nx] == '#') continue;

                    int nin = ny * M + nx;
                    int nout = nin + V;

                    addEdge(out, nin, INF);
                    addEdge(nout, in, INF);
                }
            }
        }

        int kr = (S - V) / M;
        int kc = (S - V) % M;

        int hr = T / M;
        int hc = T % M;

        if (Math.abs(kr - hr) + Math.abs(kc - hc) == 1) {
            System.out.println(-1);
            return;
        }

        int ans = 0;
        while (true) {
            int[] parent = new int[V * 2];
            Edge[] path = new Edge[V * 2];

            Arrays.fill(parent, -1);

            ArrayDeque<Integer> que = new ArrayDeque<>();
            que.add(S);
            parent[S] = S;

            while (!que.isEmpty()) {
                int cur = que.poll();

                if (cur == T) break;

                for (Edge e : graph[cur]) {
                    if (parent[e.to] != -1) continue;

                    if (e.capacity - e.flow > 0) {
                        parent[e.to] = cur;
                        path[e.to] = e;
                        que.add(e.to);
                    }
                }
            }
            if (parent[T] == -1) break;

            int f = INF;
            for (int i = T; i != S; i = parent[i]) {
                Edge e = path[i];
                f = Math.min(e.capacity - e.flow, f);
            }

            ans += f;
            for (int i = T; i != S; i = parent[i]) {
                Edge e = path[i];

                e.flow += f;
                e.reverse.flow -= f;
            }
        }

        System.out.println(ans);
    }

    static void addEdge(int from, int to, int capacity) {
        Edge forward = new Edge(to, capacity);
        Edge reverse = new Edge(from, 0);

        forward.reverse = reverse;
        reverse.reverse = forward;

        graph[from].add(forward);
        graph[to].add(reverse);
    }

}