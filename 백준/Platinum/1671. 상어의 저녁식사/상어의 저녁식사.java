import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static boolean[] v;
    static int[] match;
    static int[][] arr;
    static int N;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());

        arr = new int[N][3];
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
            arr[i][2] = Integer.parseInt(st.nextToken());
        }

        match = new int[N];
        Arrays.fill(match, -1);


        for (int i=0; i<N; i++) {
            v = new boolean[N];
            dfs(i);
            v = new boolean[N];
            dfs(i);
        }

        int ans = 0;
        for (int i=0; i<N; i++) {
            if (match[i] == -1) ans++;
        }

        System.out.println(ans);
    }

    static boolean dfs(int cur) {
        if (v[cur]) return false;
        v[cur] = true;

        for (int i=0; i<N; i++) {
            if (i == cur) continue;

            if (arr[i][0]>arr[cur][0] || arr[i][1]>arr[cur][1] || arr[i][2]>arr[cur][2]) continue;

            if(arr[i][0] == arr[cur][0] && arr[i][1] == arr[cur][1] && arr[i][2] == arr[cur][2] && i < cur) continue;
            if(match[i] == -1 || dfs(match[i])) {
                match[i] = cur;
                return true;
            }
        }
        return false;
    }

}