import java.io.*;
import java.util.*;

public class Main{
    static int N;
    static int[][] arr;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());
        arr = new int[N][2];
        HashSet<Integer> xs = new HashSet<>();
        HashSet<Integer> ys = new HashSet<>();
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());

            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
            xs.add(arr[i][0]);
            ys.add(arr[i][1]);
        }

        int[] ans = new int[N]; Arrays.fill(ans, Integer.MAX_VALUE);
        for (int x : xs) {
            for (int y : ys) {
                int[] dis = new int[N];
                for (int i=0; i<N; i++) {
                    dis[i] = Math.abs(arr[i][0] - x) + Math.abs(arr[i][1] - y);
                }
                Arrays.sort(dis);

                int sum = 0;
                for (int i=0; i<N; i++) {
                    sum += dis[i];
                    ans[i] = Math.min(ans[i], sum);
                }
            }
        }
        for (int i=0; i<N; i++){
            sb.append(ans[i]).append(" ");
        }
        System.out.println(sb);
    }




}