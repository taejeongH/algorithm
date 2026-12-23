import java.io.*;
import java.util.*;

public class Main{
    static int N;
    static int[] min;
    static int[] max;

    static int findMin(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return N+1;
        if (left <= start && end <= right) return min[node];
        int mid = (start + end) / 2;
        return Math.min(findMin(left, right, start, mid, node*2), findMin(left, right ,mid+1, end, node*2+1));
    }

    static int findMax(int left, int right, int start, int end, int node) {
        if (left > end || right < start) return 0;
        if (left <= start && end <= right) return max[node];
        int mid = (start + end) / 2;
        return Math.max(findMax(left, right, start, mid, node*2), findMax(left, right ,mid+1, end, node*2+1));
    }

    static void update(int pos, int start, int end, int node) {
        if(start>pos || end<pos) return;

        if (start == end) {
            min[node] = pos;
            max[node] = pos;
            return;
        }

        int mid = (start + end) / 2;
        update(pos, start, mid, node*2);
        update(pos, mid+1, end, node*2+1);
        min[node] = Math.min(min[node*2], min[node*2+1]);
        max[node] = Math.max(max[node*2], max[node*2+1]);
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N+1][2];
        long[] sum = new long[N+1];
        st = new StringTokenizer(br.readLine());
        for (int i=1; i<=N; i++) {
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = i;
            sum[i] = sum[i-1] + arr[i][0];
        }

        Arrays.sort(arr, (o1, o2) -> o1[0] - o2[0]);

        min = new int[N*4];
        max = new int[N*4];
        Arrays.fill(min, N+1);

        long ans = -1;
        int ansL = 0;
        int ansR = 0;
        for (int i=1; i<=N; i++) {
            int l = findMax(1, arr[i][1]-1, 1, N, 1)+1;
            int r = findMin(arr[i][1]+1, N, 1, N, 1)-1;

            long s = sum[r] - sum[l-1];
            if (s * arr[i][0] > ans) {
                ans = s*arr[i][0];
                ansL = l;
                ansR = r;
            }

            update(arr[i][1], 1, N, 1);
        }

        System.out.println(ans + "\n" + ansL + " " + ansR);

    }

}