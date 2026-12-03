import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static final int INF = 1_000_000_000;
    static int[] tree;

    static int query(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return INF;
        if (left <= start && end <= right) return tree[node];
        int mid = (start + end) / 2;
        return Math.min(query(left, right, start, mid, node*2), query(left, right, mid+1, end, node*2+1));
    }

    static void update(int pos, int start, int end, int node, int value) {
        if (end < pos || start > pos) return;

        if (start == pos && pos == end) {
            tree[node] = value;
            return;
        }

        int mid = (start+end)/2;
        update(pos, start, mid, node*2, value);
        update(pos, mid+1, end, node*2+1, value);
        tree[node] = Math.min(tree[node*2], tree[node*2+1]);
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N+1][3];
        tree = new int[N*4];
        Arrays.fill(tree, INF);

        for (int j=0; j<3; j++) {
            st = new StringTokenizer(br.readLine());
            for (int i=1; i<=N; i++) {
                int num = Integer.parseInt(st.nextToken());
                arr[num][j] = i;
            }
        }

        Arrays.sort(arr, (o1, o2) -> o1[0] - o2[0]);

        int ans = 0;
        for (int i=1; i<=N; i++) {
            if (query(1, arr[i][1] - 1, 1, N, 1) > arr[i][2]) {
                ans++;
            }
            update(arr[i][1], 1, N, 1, arr[i][2]);
        }

        System.out.println(ans);
    }


}