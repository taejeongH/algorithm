import java.io.*;
import java.util.*;

public class Main{
    static int[] min;
    static int[] max;

    static void init(int start, int end, int node) {
        if (start == end) {
            min[node] = start;
            max[node] = start;
            return;
        }

        int mid = (start+end)/2;
        init(start, mid, node*2);
        init(mid+1, end, node*2+1);
        min[node] = Math.min(min[node*2], min[node*2+1]);
        max[node] = Math.max(max[node*2], max[node*2+1]);
    }

    static void update(int pos, int start, int end, int node, int value) {
        if (pos < start || pos > end) return;
        if (start == end) {
            min[node] = value;
            max[node] = value;
            return;
        }
        int mid = (start+end)/2;
        update(pos, start, mid, node*2, value);
        update(pos, mid+1, end, node*2+1, value);
        min[node] = Math.min(min[node*2], min[node*2+1]);
        max[node] = Math.max(max[node*2], max[node*2+1]);
    }

    static int[] getMin(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return new int [] {Integer.MAX_VALUE, 0};

        if(left <= start && end <= right) return new int [] {min[node], max[node]};
        int mid = (start+end)/2;
        int[] l = getMin(left, right, start, mid, node*2);
        int[] r = getMin(left, right, mid+1, end, node*2+1);
        return new int [] {
                Math.min(l[0], r[0]), Math.max(l[1], r[1])
        };
    }



    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for (int tc=0; tc<T; tc++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());

            min = new int[N*4];
            Arrays.fill(min, Integer.MAX_VALUE);
            max = new int[N*4];
            int[] arr = new int[N];
            for (int i = 0; i < N; i++) {
                arr[i] = i;
            }
            init(0, N-1, 1);

            for (int k=0; k<K; k++) {
                st = new StringTokenizer(br.readLine());
                int Q = Integer.parseInt(st.nextToken());
                int A = Integer.parseInt(st.nextToken());
                int B = Integer.parseInt(st.nextToken());

                if (Q == 0) {
                    int temp = arr[A];
                    arr[A] = arr[B];
                    arr[B] = temp;

                    update(A, 0, N-1, 1, arr[A]);
                    update(B, 0, N-1, 1, arr[B]);
                } else {
                    int[] ans = getMin(A, B, 0, N-1, 1);
                    if (ans[0] < A || ans[1] > B) {
                        sb.append("NO").append("\n");
                    } else {
                        sb.append("YES").append("\n");
                    }

                }
            }
        }

        System.out.println(sb);
    }




}