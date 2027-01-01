import java.io.*;
import java.util.*;

public class Main{
    static List<Integer>[] g;
    static int[] in, out, depth, tree;
    static int cnt;

    static void update(int pos, int start, int end, int node) {
        if (pos<start || pos>end) return;

        if (start==end) {
            tree[node] += 1;
            return;
        }
        int mid = (start+end)/2;
        update(pos, start, mid, node*2);
        update(pos, mid+1, end, node*2+1);
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    static int query(int left, int right, int start, int end, int node) {
        if(left>end || right<start) return 0;

        if(left <= start && end <= right) return tree[node];
        int mid = (start+end)/2;
        return query(left, right, start, mid, node*2) + query(left, right, mid+1, end, node*2+1);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        g = new List[N+1]; for (int i=1; i<=N; i++) g[i] = new ArrayList<>();
        for (int i=0; i<N-1; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            g[s].add(e);
            g[e].add(s);
        }

        in = new int[N+1];
        out = new int[N+1];
        depth = new int[N+1];
        depth[C] = 1;
        dfs(C, C);

        tree = new int[N*4];

        int Q = Integer.parseInt(br.readLine());
        for (int q=0; q<Q; q++) {
            st = new StringTokenizer(br.readLine());
            int order = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());

            if (order == 1) {
                //물 채우기
                update(in[a], 1, cnt, 1);
            } else {
                sb.append((long) query(in[a], out[a], 1, cnt, 1) * depth[a]).append("\n");
            }
        }

        System.out.println(sb);
    }

    static void dfs(int cur, int parent) {
        in[cur] = ++cnt;

        for (int nxt : g[cur]) {
            if(nxt == parent) continue;
            depth[nxt] = depth[cur] + 1;
            dfs(nxt, cur);
        }
        out[cur] = cnt;
    }


}