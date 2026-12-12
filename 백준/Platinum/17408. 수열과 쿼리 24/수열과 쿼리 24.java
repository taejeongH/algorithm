import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int N;
    static int[] arr, tree;

    static void init(int start, int end, int node) {
        if (start == end) {
            tree[node] = start;
            return;
        }

        int mid = (start + end) / 2;
        init(start, mid, node*2);
        init(mid+1, end, node*2+1);

        if (arr[tree[node*2]] < arr[tree[node*2+1]]) {
            tree[node] = tree[node*2+1];
        } else {
            tree[node] = tree[node*2];
        }
    }

    static void update(int pos, int start, int end, int node) {
        if (pos > end || pos < start) return;

        if (pos == start && end == pos) {
            return;
        }

        int mid = (start + end)/2;
        update(pos, start, mid, node*2);
        update(pos, mid+1, end, node*2+1);

        if (arr[tree[node*2]] < arr[tree[node*2+1]]) {
            tree[node] = tree[node*2+1];
        } else {
            tree[node] = tree[node*2];
        }
    }

    static int query(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return 0;

        if (left <= start && end <= right) return tree[node];
        int mid = (start + end) / 2;
        int l = query(left, right, start, mid, node*2);
        int r = query(left, right, mid+1, end, node*2+1);
        if (arr[l] < arr[r]) return r;
        return l;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());
        arr = new int[N+1];
        st = new StringTokenizer(br.readLine());
        for (int i=1; i<=N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        arr[0] = Integer.MAX_VALUE * -1;

        tree = new int[N*4];
        init(1, N, 1);

        int M = Integer.parseInt(br.readLine());
        for (int q=0; q<M; q++) {
            st = new StringTokenizer(br.readLine());
            int order = Integer.parseInt(st.nextToken());

            if (order == 1) {
                int i = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                arr[i] = v;
                update(i, 1, N, 1);
            } else {
                int l = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());

                int ans = query(l, r, 1, N, 1);
                int left = query(l, ans-1, 1, N, 1);
                int right = query(ans+1, r, 1, N, 1);
                sb.append(arr[ans] + Math.max(arr[left], arr[right])).append("\n");
            }
        }
        System.out.println(sb);
    }


}