import java.io.*;
import java.util.*;

public class Main{
    static List<Integer>[] g;
    static final int LOG = 17;
    static int[][] parents;
    static int[] depth;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        g = new List[N+1]; for(int i=1; i<=N; i++) g[i] = new ArrayList<>();
        for (int i=0; i<N-1; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            g[s].add(e);
            g[e].add(s);
        }

        parents = new int[N+1][LOG];
        depth = new int[N+1];
        dfs(1, 1);

        for (int j=1; j<LOG; j++) {
            for (int i=1; i<=N; i++) {
                parents[i][j] = parents[parents[i][j-1]][j-1];
            }
        }

        int Q = Integer.parseInt(br.readLine());
        for (int q=0; q<Q; q++) {
            st = new StringTokenizer(br.readLine());
            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());
            int C = Integer.parseInt(st.nextToken());

            int M1 = minpoint(A, B);
            int M2 = minpoint(A, C);
            int M3 = minpoint(B, C);

            int ans = -1;

            if (M1 != -1 && dist(M1, A) == dist(M1, C)) {
                ans = M1;
            } else if (M2 != -1 && dist(M2, A) == dist(M2, B)) {
                ans = M2;
            } else if (M3 != -1 && dist(M3, B) == dist(M3, A)) {
                ans = M3;
            }

            sb.append(ans).append("\n");
        }

        System.out.println(sb);
    }

    static void dfs(int cur, int parent) {
        for (int nxt : g[cur]) {
            if (parent == nxt) continue;
            depth[nxt] = depth[cur] + 1;
            parents[nxt][0] = cur;
            dfs(nxt, cur);
        }
    }

    static int dist(int a, int b) {
        return depth[a]+depth[b] - 2 * depth[lca(a, b)];
    }

    static int minpoint(int a, int b) {
        int dis = dist(a, b);
        if (dis % 2 == 1) return -1;

        dis /= 2;
        int node = depth[a] >= depth[b] ? a : b;
        for (int i = 0; i < LOG; i++) {
            if ((dis & (1 << i)) != 0) {
                node = parents[node][i];
            }
        }

        return node;
    }

    static int lca(int a, int b) {
        if (depth[a] < depth[b]) {
            int tmp = a;
            a = b;
            b = tmp;
        }

        int diff = depth[a] - depth[b];

        for (int i=LOG-1; i>=0; i--) {
            if ((diff & (1 << i)) != 0) {
                a = parents[a][i];
            }
        }

        if (a == b) return a;

        for (int i=LOG-1; i>=0; i--) {
            if (parents[a][i] != parents[b][i]) {
                a = parents[a][i];
                b = parents[b][i];
            }
        }
        return parents[a][0];
    }


}