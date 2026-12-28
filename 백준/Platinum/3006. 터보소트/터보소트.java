import java.io.*;
import java.util.*;

public class Main{
    static int[] tree;

    static int query(int left, int right, int start, int end, int node) {
        if(left > end || right < start) return 0;
        if (left <= start && end <= right) return tree[node];
        int mid = (start+end)/2;
        return query(left, right, start, mid, node*2) + query(left, right, mid+1, end, node*2+1);
    }

    static void update(int pos, int start, int end, int node) {
        if (pos < start || pos > end) return;
        if (start == end) {
            tree[node] += 1;
            return;
        }
        int mid = (start+end)/2;
        update(pos, start, mid, node*2);
        update(pos, mid+1, end, node*2+1);
        tree[node] = tree[node*2]+tree[node*2+1];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N+1];
        for (int i=1; i<=N; i++) {
            arr[Integer.parseInt(br.readLine())] = i;
        }
        tree = new int[N*4];
        int l = 1;
        int r = N;
        for (int i = 0; i < N; i++) {
            if (i % 2 == 0) {
                sb.append(arr[l] - 1 - query(1, arr[l] - 1, 1, N, 1)).append("\n");
                update(arr[l], 1, N, 1);
                l++;
            } else {
                sb.append(N - arr[r] - query(arr[r] + 1, N, 1, N, 1)).append("\n");
                update(arr[r], 1, N, 1);
                r--;
            }
        }

        System.out.println(sb);
    }

}