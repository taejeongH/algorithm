import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{
    static int[] parent;
    static long[] weight;

    static void union(int x, int y, int w) {
        int xRoot = find(x);
        int yRoot = find(y);

        if(xRoot == yRoot) return;

        parent[yRoot] = xRoot;
        weight[yRoot] = weight[x] + w - weight[y];
    }

    static int find(int x) {
        if (parent[x] == x) return x;

        int p = parent[x];
        int root = find(p);

        weight[x] += weight[p];
        parent[x] = root;

        return root;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        while (true) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            if (N==0 && M==0) break;

            parent = new int[N+1];
            for (int i=1; i<=N; i++) parent[i] = i;
            weight = new long[N+1];

            for (int i=0; i<M; i++) {
                st = new StringTokenizer(br.readLine());

                String order = st.nextToken();
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                if (order.equals("!")) {
                    int w = Integer.parseInt(st.nextToken());
                    union(a, b, w);
                } else {
                    if (find(a) != find(b)) {
                        sb.append("UNKNOWN").append("\n");
                    } else {
                        sb.append(weight[b] - weight[a]).append("\n");
                    }
                }
            }
        }


        System.out.println(sb);
    }

}