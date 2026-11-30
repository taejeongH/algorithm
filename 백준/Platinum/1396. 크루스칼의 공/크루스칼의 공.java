import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int[] parent, temperature, size, depth;
    static int nodeCount;
    static List<Integer>[] g;
    static int[][] parents;
    static final int LOG = 18;

    static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    static void union(int x, int y, int w) {
        int xRoot = find(x);
        int yRoot = find(y);

        if(xRoot == yRoot) return;

        int newNode = ++nodeCount;

        parent[xRoot] = newNode;
        parent[yRoot] = newNode;

        temperature[newNode] = w;
        size[newNode] = size[xRoot] + size[yRoot];

        g[newNode].add(xRoot);
        g[newNode].add(yRoot);
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] edges = new int[M][3];
        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());

            edges[i][0] = Integer.parseInt(st.nextToken());
            edges[i][1] = Integer.parseInt(st.nextToken());
            edges[i][2] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(edges, (o1, o2) -> o1[2] - o2[2]);
        parent = new int[2 * N];
        size = new int[2 * N];
        temperature = new int[2 * N];
        depth = new int[2 * N];
        parents = new int[2*N][LOG];

        for (int i=1; i<2*N; i++) {
            parent[i] = i;
            size[i] = 1;
            temperature[i] = -1;
        }

        nodeCount = N;
        g = new List[2*N]; for(int i=1; i<2*N; i++) g[i] = new ArrayList<>();
        for (int i=0; i<M; i++) {
            union(edges[i][0], edges[i][1], edges[i][2]);
        }

        for (int i = 1; i <= nodeCount; i++) {
            if (parent[i] == i) {
                dfs(i, 0);
            }
        }

        for (int j=1; j<LOG; j++) {
            for (int i=1; i<=nodeCount; i++) {
                parents[i][j] = parents[parents[i][j-1]][j-1];
            }
        }

        int Q = Integer.parseInt(br.readLine());
        for (int q=0; q<Q; q++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            if (find(s) != find(e)) {
                sb.append(-1).append("\n");
                continue;
            }

            int node = lca(s, e);

            sb.append(temperature[node]).append(" ").append(size[node]).append("\n");
        }

        System.out.println(sb);
    }

    static void dfs(int cur, int parent) {
        for (int nxt : g[cur]) {
            depth[nxt] = depth[cur] + 1;
            parents[nxt][0] = cur;

            dfs(nxt, cur);
        }
    }

    static int lca(int a, int b) {
        if (depth[a] < depth[b]) {
            int tmp = a;
            a = b;
            b = tmp;
        }

        int diff = depth[a] - depth[b];
        for (int k=LOG-1; k>=0; k--) {
            if ((diff & (1 << k)) != 0) {
                a = parents[a][k];
            }
        }

        if(a==b) return a;

        for (int k=LOG-1; k>=0; k--) {
            if (parents[a][k] != parents[b][k]) {
                a = parents[a][k];
                b = parents[b][k];
            }
        }

        return parents[a][0];
    }

}