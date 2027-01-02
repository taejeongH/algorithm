import java.io.*;
import java.util.*;

public class Main{
    static int[] arr;
    static int[][] tree;

    static void init(int start, int end, int node) {
        tree[node] = new int[end-start+1];
        if (start == end) {
            tree[node][0] = arr[start];
            return;
        }
        int mid = (start + end)/2;
        init(start, mid, node*2);
        init(mid+1, end, node*2+1);

        int l = 0;
        int r = 0;
        int[] L = tree[node*2];
        int[] R = tree[node*2+1];
        int idx = 0;
        while(l < L.length && r < R.length) {
            if (L[l] < R[r]) {
                tree[node][idx++] = L[l++];
            } else {
                tree[node][idx++] = R[r++];
            }
        }

        while (l < L.length) {
            tree[node][idx++] = L[l++];
        }

        while (r < R.length) {
            tree[node][idx++] = R[r++];
        }
    }

    static int query(int left, int right, int start, int end, int node, int x) {
        if (left > end || right < start) return 0;

        if (left <= start && end <= right) {
            return upperBound(tree[node], x);
        }
        int mid = (start + end) / 2;
        return query(left, right, start, mid, node * 2, x) + query(left, right, mid + 1, end, node * 2 + 1, x);
    }

    static int upperBound(int[] arr, int val) {
        int l = 0;
        int r = arr.length;
        while(l<r) {
            int mid = (r+l)/2;
            if (arr[mid] <= val) {
                l = mid+1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        arr = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        tree = new int[N*4][];
        init(0, N-1, 1);

        for (int q=0; q<M; q++) {
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            int l = -1_000_000_000;
            int r = 1_000_000_000;

            while (l < r) {
                int x = l + (r - l) / 2;

                int cnt = query(i-1, j-1, 0, N-1, 1, x);

                if (cnt >= k) {
                    r = x;
                } else {
                    l = x + 1;
                }
            }

            sb.append(l).append("\n");
        }

        System.out.println(sb);
    }

}