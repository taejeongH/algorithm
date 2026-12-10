import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int M = Integer.parseInt(br.readLine());
        int[][] queries = new int[M][3];
        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            queries[i][0] = Integer.parseInt(st.nextToken())-1;
            queries[i][1] = Integer.parseInt(st.nextToken())-1;
            queries[i][2] = i;
        }

        int block = (int) Math.sqrt(N);

        Arrays.sort(queries, (a, b) -> {
            if (a[0] / block == b[0] / block) {
                return Integer.compare(a[1], b[1]);
            }

            return Integer.compare(a[0] / block, b[0] / block);
        });

        int l = 0;
        int r = -1;

        int[] ans = new int[M];
        Arrays.fill(ans, -1);
        int[] cnt = new int[C+1];
        for (int i=0; i<M; i++) {
            int L = queries[i][0];
            int R = queries[i][1];

            while (l > L) cnt[arr[--l]]++;
            while (r < R) cnt[arr[++r]]++;

            while (l < L) cnt[arr[l++]]--;
            while (r > R) cnt[arr[r--]]--;

            int len = R - L + 1;
            for (int j=1; j<=C; j++) {
                if(cnt[j] > len / 2) {
                    ans[queries[i][2]] = j;
                    break;
                }
            }
        }

        for (int i=0; i<M; i++) {
            if (ans[i] == -1) {
                sb.append("no").append("\n");
            } else {
                sb.append("yes ").append(ans[i]).append("\n");
            }
        }

        System.out.println(sb);
    }


}