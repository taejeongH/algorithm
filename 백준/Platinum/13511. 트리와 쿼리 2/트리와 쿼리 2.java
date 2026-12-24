import java.io.*;
import java.util.*;

public class Main{
    static final int LOG = 17;
    static int N;
    static int[] depth;
    static int[][] parents;
    static long[][] distance;
    static List<int[]>[] g;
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
            int c = Integer.parseInt(st.nextToken());
            g[s].add(new int[] {e, c});
            g[e].add(new int[] {s, c});
        }

        depth = new int[N+1];
        parents = new int[N+1][LOG];
        distance = new long[N+1][LOG];

        dfs(1, 1);

        for (int j=1; j<LOG; j++) {
            for (int i=1; i<=N; i++) {
                parents[i][j] = parents[parents[i][j-1]][j-1];
                distance[i][j] = distance[parents[i][j-1]][j-1] + distance[i][j-1];
            }
        }

        int M = Integer.parseInt(br.readLine());
        for (int q=0; q<M; q++) {
            st = new StringTokenizer(br.readLine());
            int order = Integer.parseInt(st.nextToken());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long ans = 0;
            if (order == 1) {
                ans = lca(u, v)[0];
            } else {
                int k = Integer.parseInt(st.nextToken()) - 1;
                int p = (int) lca(u, v)[1];
                int toV = depth[v] - depth[p];
                int toU = depth[u] - depth[p];
                if (toU >= k) {
                    ans = find(u, k);
                } else {

                    ans = find(v, toV - (k - toU));
                }
            }
            sb.append(ans).append("\n");
        }

        System.out.println(sb);
    }

    static void dfs(int cur, int parent) {
        for (int[] nxt : g[cur]) {
            if (nxt[0] == parent) continue;

            distance[nxt[0]][0] = nxt[1];
            parents[nxt[0]][0] = cur;
            depth[nxt[0]] = depth[cur]+1;
            dfs(nxt[0], cur);
        }
    }

    static long[] lca(int a, int b) {
        if (depth[a] < depth[b]) {
            int tmp = a;
            a = b;
            b = tmp;
        }
        long dis = 0;
        int diff = depth[a] - depth[b];
        for (int i=0; i<LOG; i++) {
            if ((diff & (1 << i)) != 0) {
                dis += distance[a][i];
                a = parents[a][i];
            }
        }

        if (a==b) return new long[] {dis, a};

        for (int i=LOG-1; i>=0; i--) {
            if (parents[a][i] != parents[b][i]) {
                dis += distance[a][i] + distance[b][i];
                a = parents[a][i];
                b = parents[b][i];
            }
        }

        dis += distance[a][0] + distance[b][0];
        return new long[] {dis, parents[a][0]};
    }

    static int find(int a, int cnt) {
        for (int i=0; i<LOG; i++) {
            if ((cnt & (1 << i))!= 0) {
                a = parents[a][i];
            }
        }
        return a;
    }


}