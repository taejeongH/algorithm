import java.io.*;
import java.util.*;

public class Main{
    static int N,M;
    static int[] match;
    static List<Integer>[] g;
    static boolean[] v;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        g = new List[N]; for (int i=0; i<N; i++) g[i] = new ArrayList<>();

        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            int cnt = Integer.parseInt(st.nextToken());
            for (int j=0; j<cnt; j++) {
                g[i].add(Integer.parseInt(st.nextToken()));
            }
        }

        match = new int[M+1]; Arrays.fill(match, -1);

        for (int i=0; i<N; i++) {
            v = new boolean[N];
            dfs(i);
            v = new boolean[N];
            dfs(i);
        }

        int ans = 0;
        for (int i=1; i<=M; i++) {
            if (match[i] != -1) ans++;
        }

        System.out.println(ans);
    }

    static boolean dfs(int cur) {
        if (v[cur]) return false;
        v[cur] = true;

        for (int nxt : g[cur]) {
            if (match[nxt]==-1 || dfs(match[nxt])) {
                match[nxt] = cur;
                return true;
            }
        }
        return false;
    }


}