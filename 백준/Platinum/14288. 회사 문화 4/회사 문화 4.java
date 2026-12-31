import java.io.*;
import java.util.*;

public class Main{
    static List<Integer>[] g;
    static int[] in;
    static int[] out;
    static int cnt;
    static int[] tree1;
    static int[] tree2;

    static void update1(int left, int right, int start, int end, int node, int value) {
        if (left>end || right<start) return;

        if (start == end) {
            tree1[node] += value;
            return;
        }

        int mid = (start+end)/2;
        update1(left, right, start, mid, node*2, value);
        update1(left, right, mid+1, end, node*2+1, value);
        tree1[node] = tree1[node*2] + tree1[node*2+1];
    }

    static void update2(int pos, int start, int end, int node, int value) {
        if (pos > end || pos < start) return;

        if (start == end) {
            tree2[node] += value;
            return;
        }

        int mid = (start+end)/2;
        update2(pos, start, mid, node*2, value);
        update2(pos, mid+1, end, node*2+1, value);
        tree2[node] = tree2[node*2] + tree2[node*2+1];
    }

    static int query1(int pos, int start, int end, int node) {
        if (pos > end || pos < start) return 0;
        if (start == end) return tree1[node];
        int mid = (start+end)/2;
        return query1(pos, start, mid, node*2) + query1(pos, mid+1, end, node*2+1);
    }

    static int query2(int left, int right, int start, int end, int node) {
        if (left>end || right<start) return 0;

        if(left <= start && end <= right) return tree2[node];

        int mid = (start+end)/2;
        return query2(left, right, start, mid, node*2) + query2(left, right, mid+1, end, node*2+1);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        g = new List[N+1]; for (int i=1; i<=N; i++) g[i] = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        for (int i=1; i<=N; i++) {
            int p = Integer.parseInt(st.nextToken());
            if(i!=1) g[p].add(i);
        }

        in = new int[N+1];
        out = new int[N+1];
        dfs(1);

        tree1 = new int[cnt*4];
        tree2 = new int[cnt*4];
        int dir = 0;
        for (int q=0; q<M; q++) {
            st = new StringTokenizer(br.readLine());
            int order = Integer.parseInt(st.nextToken());

            if (order == 1) {
                int i = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                if (dir == 0) {
                    update1(in[i], out[i], 1, cnt, 1, w);
                } else {
                    update2(in[i], 1, cnt, 1, w);
                }
            } else if (order == 2) {
                int i = Integer.parseInt(st.nextToken());
                sb.append(query1(in[i], 1, cnt, 1) + query2(in[i], out[i], 1, cnt, 1)).append("\n");
            } else {
                dir ^= 1;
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