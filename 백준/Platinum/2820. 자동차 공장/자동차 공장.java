import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int N, M;
    static int[] in, out, salary, tree, lazy;
    static List<Integer>[] g;
    static int cnt;

    static void init(int start, int end, int node) {
        if (start == end) {
            tree[node] = salary[start];
            return;
        }

        int mid = (start + end) / 2;
        init(start, mid, node*2);
        init(mid+1, end, node*2+1);
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    static void update(int left, int right, int start, int end, int node, int value) {
        propagate(start, end, node);
        if (left > end || right < start) return;

        if (left <= start && end <= right) {
            lazy[node] += value;
            propagate(start, end, node);
            return;
        }

        int mid = (start + end)/2;
        update(left, right, start, mid, node*2, value);
        update(left, right, mid+1, end, node*2+1, value);
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    static int query(int left, int right, int start, int end, int node) {
        propagate(start, end, node);
        if (left > end || right < start) return 0;

        if (left <= start && end <= right) return tree[node];
        int mid = (start + end) / 2;
        return query(left, right, start, mid, node*2) + query(left, right, mid+1, end, node*2+1);
    }

    static void propagate(int start, int end, int node) {
        tree[node] += (end - start + 1) * lazy[node];
        if (start != end) {
            lazy[node*2] += lazy[node];
            lazy[node*2+1] += lazy[node];
        }
        lazy[node] = 0;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());


        g = new List[N+1]; for (int i=1; i<=N; i++) g[i] = new ArrayList<>();
        salary = new int[N+1];
        salary[1] = Integer.parseInt(br.readLine());
        for (int i=2; i<=N; i++) {
            st = new StringTokenizer(br.readLine());
            salary[i] = Integer.parseInt(st.nextToken());
            g[Integer.parseInt(st.nextToken())].add(i);
        }

        cnt = 0;
        in = new int[N+1];
        out = new int[N+1];
        dfs(1);

        int[] ordered = new int[N+1];
        for (int i = 1; i <= N; i++) {
            ordered[in[i]] = salary[i];
        }

        salary = ordered;

        tree = new int[N*4];
        lazy = new int[N*4];
        init(1, N, 1);

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            String order = st.nextToken();
            int node = Integer.parseInt(st.nextToken());
            if (order.equals("p")) {
                //update
                int amount = Integer.parseInt(st.nextToken());
                update(in[node] + 1, out[node], 1, N, 1, amount);
            } else {
                //query
                sb.append(query(in[node], in[node], 1, N, 1)).append("\n");
            }
        }

        System.out.println(sb);
    }

    static void dfs(int cur) {
        in[cur] = ++cnt;
        for (int nxt : g[cur]) {
            dfs(nxt);
        }
        out[cur] = cnt;
    }

}