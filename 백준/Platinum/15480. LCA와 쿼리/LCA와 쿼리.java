import java.io.*;
import java.util.*;

public class Main{
    static int N, M;
    static List<Integer>[] g;
    static int[][] parent;
    static int[] depth;
    static final int LOG = 17;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());
        g = new List[N+1]; for (int i=1; i<=N; i++) g[i] = new ArrayList<>();

        for (int i=0; i<N-1; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            g[s].add(e);
            g[e].add(s);
        }
        parent = new int[N+1][LOG];
        depth = new int[N+1];
        dfs(1, 1);
        for (int j=1; j<LOG; j++) {
            for (int i=1; i<=N; i++) {
                parent[i][j] = parent[parent[i][j-1]][j-1];
            }
        }

        int M = Integer.parseInt(br.readLine());
        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            sb.append(cal(r, u, v)).append("\n");
        }
        System.out.println(sb);
    }

    static void dfs(int cur, int pre) {
        for (int nxt : g[cur]) {
            if (nxt == pre) continue;
            parent[nxt][0] = cur;
            depth[nxt] = depth[cur] + 1;
            dfs(nxt, cur);
        }
    }

    static int cal(int r, int u, int v) {
        int a = lca(r, u);
        int b = lca(r, v);
        int c = lca(u, v);

        if (a == b) return c;
        if (a == c) return b;
        return a;
    }

    static int lca(int a, int b) {
        if (depth[a] < depth[b]) {
            int tmp = a;
            a = b;
            b = tmp;
        }

        int diff = depth[a] - depth[b];
        for (int i=0; i<LOG; i++) {
            if ((diff & (1 << i)) != 0) {
                a = parent[a][i];
            }
        }

        if(a == b) return a;

        for (int i = LOG - 1; i >= 0; i--) {
            if (parent[a][i] != parent[b][i]) {
                a = parent[a][i];
                b = parent[b][i];
            }
        }

        return parent[a][0];
    }


}