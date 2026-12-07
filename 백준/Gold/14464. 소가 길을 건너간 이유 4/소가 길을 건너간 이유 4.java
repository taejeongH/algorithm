import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int C, N;
    static int[] chicken;
    static int[][] cow;
    static int[][] dp;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        C = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        chicken = new int[C];
        for (int i=0; i<C; i++) {
            chicken[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(chicken);

        cow = new int[N][2];
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            cow[i][0] = Integer.parseInt(st.nextToken());
            cow[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(cow, (o1, o2) -> {
            return o1[0] - o2[0];
        });

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int j = 0;
        int ans = 0;
        for (int i=0; i<C; i++) {

            while (j < N && chicken[i] >= cow[j][0]) {
                pq.add(cow[j++][1]);
            }

            while(!pq.isEmpty() && chicken[i] > pq.peek()) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                pq.poll();
                ans++;
            }
        }

        System.out.println(ans);
    }

}