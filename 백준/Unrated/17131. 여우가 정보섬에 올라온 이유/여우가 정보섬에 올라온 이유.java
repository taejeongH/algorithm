import java.io.*;
import java.util.*;

public class Main{
    static int[] tree;
    static final int MOD = 1000000007;
    static int query(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return 0;
        if (left <= start && end <= right) return tree[node];
        int mid = (start+end)/2;
        return query(left, right, start, mid, node*2) + query(left, right, mid+1, end, node*2+1);
    }

    static void update(int pos, int start, int end, int node) {
        if (pos<start || pos>end) return;
        if (start == end) {
            tree[node] += 1;
            return;
        }
        int mid = (start+end)/2;
        update(pos, start, mid, node*2);
        update(pos, mid+1, end, node*2+1);
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N][2];
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken()) + 200_000;
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr, (o1, o2) -> o2[1] - o1[1]);

        int MAX = 400000;
        tree = new int[4 * (MAX + 1)];

        int i = 0;
        long ans = 0;

        while (i < N) {
            int cur = i;
            int y = arr[i][1];

            while (i < N && arr[i][1] == y) {
                int x = arr[i][0];

                int left = query(0, x-1, 0, MAX, 1);
                int right = query(x+1, MAX, 0, MAX, 1);

                ans = (ans + (long) left * right) % MOD;
                i++;
            }

            for (int j = cur; j < i; j++) {
                update(arr[j][0], 0, MAX, 1);
            }
        }

        System.out.println(ans);
    }

}