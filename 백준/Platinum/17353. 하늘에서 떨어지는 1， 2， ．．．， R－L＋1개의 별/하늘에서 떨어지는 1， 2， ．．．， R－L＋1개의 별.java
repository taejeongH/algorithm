import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static long[] tree;
    static long[] lazy;

    static void init(int[] arr, int start, int end, int node) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start+end)/2;
        init(arr, start, mid, node*2);
        init(arr, mid+1, end, node*2+1);
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    static void update(int left, int right, int start, int end, int node, int value) {
        propagate(start, end, node);
        if (end < left || start > right) return;

        if(left <= start && end <= right) {
            lazy[node] += value;
            propagate(start, end, node);
            return;
        }

        int mid = (start + end) / 2;
        update(left, right, start, mid, node*2, value);
        update(left, right, mid+1, end, node*2+1, value);
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    static long query(int left, int right, int start, int end, int node) {
        propagate(start, end, node);
        if (end < left || start > right) return 0;

        if(left <= start && end <= right) {
            return tree[node];
        }
        int mid = (start + end) / 2;
        return query(left, right, start, mid, node*2) + query(left, right, mid+1, end, node*2+1);
    }

    static void propagate(int s, int e, int node) {
        if(lazy[node] == 0) return;

        tree[node] += lazy[node] * (e-s+1);

        if(s != e) {
            lazy[node*2] += lazy[node];
            lazy[node*2+1] += lazy[node];
        }

        lazy[node] = 0;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N+1];
        st = new StringTokenizer(br.readLine());
        int prev = 0;
        for (int i = 1; i <= N; i++) {
            int cur = Integer.parseInt(st.nextToken());
            arr[i] = cur - prev;
            prev = cur;
        }

        tree = new long[N*4];
        lazy = new long[N*4];
        init(arr, 1, N, 1);

        int Q = Integer.parseInt(br.readLine());
        for (int q=0; q<Q; q++) {
            st = new StringTokenizer(br.readLine());
            int order = Integer.parseInt(st.nextToken());
            if(order == 1) {
                int l = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());
                update(l, r, 1, N, 1, 1);
                update(r+1, r+1, 1, N, 1, -(r-l+1));
            } else {
                int pos = Integer.parseInt(st.nextToken());
                sb.append(query(1, pos, 1, N, 1)).append("\n");

            }
        }

        System.out.println(sb);
    }

}