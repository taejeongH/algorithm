import java.io.*;
import java.util.*;

public class Main{
    static int N, sy, sx;
    static int[] heights;
    static char[][] map;
    static int[][] height;
    static int cnt;

    static int[] dx = {0, 1, 1 ,1 , 0, -1, -1, -1};
    static int[] dy = {-1, -1, 0, 1, 1, 1, 0, -1};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());

        map = new char[N][N];
        height = new int[N][N];

        heights = new int[N*N];
        for (int i=0; i<N; i++) {
            String input = br.readLine();
            for (int j=0; j<N; j++) {
                map[i][j] = input.charAt(j);
                if (map[i][j] == 'P') {
                    sy = i;
                    sx = j;
                } else if(map[i][j] == 'K') {
                    cnt++;
                }
            }
        }

        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<N; j++) {
                height[i][j] = Integer.parseInt(st.nextToken());
                heights[i*N+j] = height[i][j];
            }
        }
        Arrays.sort(heights);

        int l = 0;
        int r = 0;
        int ans = Integer.MAX_VALUE;
        while (l < N*N && r < N*N) {
            if (bfs(l, r)) {
                ans = Math.min(ans, heights[r] - heights[l]);
                l++;
            } else {
                r++;
            }
        }

        System.out.println(ans);
    }

    static boolean bfs(int l, int r) {
        if (height[sy][sx] < heights[l] || height[sy][sx] > heights[r]) return false;
        ArrayDeque<int[]> que = new ArrayDeque<>();
        boolean[][] v = new boolean[N][N];
        que.add(new int[] {sy, sx});
        v[sy][sx] = true;
        int count = 0;
        while(!que.isEmpty()) {
            int[] now = que.poll();
            int y = now[0];
            int x = now[1];

            if (map[y][x] == 'K' && ++count == cnt) return true;

            for (int i=0; i<dx.length; i++) {
                int ny = y+dy[i];
                int nx = x+dx[i];
                if(ny<0 || ny>=N || nx<0|| nx>=N) continue;
                if (height[ny][nx] > heights[r] || height[ny][nx] < heights[l]) continue;
                if (v[ny][nx]) continue;
                v[ny][nx] = true;
                que.add(new int[] {ny, nx});
            }
        }
        return false;
    }


}