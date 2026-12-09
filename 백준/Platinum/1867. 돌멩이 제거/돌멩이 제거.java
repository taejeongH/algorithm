import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static boolean[] v;
    static List<Integer>[] g;
    static int[] match;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        g = new List[N+1];
        for (int i=1; i<=N; i++) g[i] = new ArrayList<>();
        for (int i=0; i<K; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            g[s].add(e);
        }

        int ans = 0;
        match = new int[N+1];
        Arrays.fill(match, -1);
        for (int i=1; i<=N; i++) {
            v = new boolean[N+1];
            if (dfs(i)) {
                ans++;
            }
        }
        System.out.println(ans);
    }

    static boolean dfs(int node) {
        if (v[node]) return false;

        v[node] = true;

        for (int nxt: g[node]) {
            if (match[nxt] == -1 || dfs(match[nxt])) {
                match[nxt] = node;
                return true;
            }
        }
        return false;
    }

}