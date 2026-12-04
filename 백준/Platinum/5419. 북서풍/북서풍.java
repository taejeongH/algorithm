import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int[] tree;

    static void update(int pos, int start, int end, int node) {
        if (pos < start || pos > end) return;
        if (start == pos && pos == end) {
            tree[node] += 1;
            return;
        }
        int mid = (start + end) /2;
        if (pos <= mid) {
            update(pos, start, mid, node*2);
        } else {
            update(pos, mid+1, end, node*2+1);
        }
        tree[node] = tree[node*2] + tree[node*2+1];
    }

    static int query(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return 0;

        if(left <= start && end <= right) return tree[node];

        int mid = (start+end)/2;
        return query(left, right, start, mid, node*2) + query(left, right, mid+1, end, node*2+1);
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());


        for (int tc=0; tc<T; tc++) {
            int N = Integer.parseInt(br.readLine());

            int[][] arr = new int[N][2];
            int[] ys = new int[N];
            for (int i=0; i<N; i++) {
                st = new StringTokenizer(br.readLine());
                arr[i][0] = Integer.parseInt(st.nextToken());
                arr[i][1] = Integer.parseInt(st.nextToken());

                ys[i] = arr[i][1];
            }

            Arrays.sort(ys);
            Map<Integer, Integer> map = new HashMap<>();

            int idx = 0;
            for (int y : ys) {
                if (!map.containsKey(y)) {
                    map.put(y, idx++);
                }
            }
            tree = new int[idx*4];
            Arrays.sort(arr, (o1, o2) -> {
                if (o1[0] == o2[0]) return o2[1] - o1[1];
                return o1[0] - o2[0];
            });

            long ans = 0;
            for (int i=0; i<N; i++) {
                ans += query(map.get(arr[i][1]), idx-1, 0, idx-1, 1);
                update(map.get(arr[i][1]), 0, idx-1, 1);
            }
            sb.append(ans).append("\n");

        }
        System.out.println(sb);
    }


}