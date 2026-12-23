import java.io.*;
import java.util.*;

public class Main{
    static final int INF = 1_000_000_000;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        int H = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());

        int[][] map = new int[H][W];
        for (int i=0; i<H; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<W; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[][] dp = new int[H][W];
        dp[0][0] = N-1;
        for (int i=0; i<H; i++) {
            for (int j=0; j<W; j++) {

                if (i-1 >=0) {
                    if (dp[i-1][j] % 2 ==0) {
                        dp[i][j] += dp[i-1][j]/2;
                    } else {
                        if (map[i-1][j] == 0) {
                            dp[i][j] += dp[i-1][j]/2 + 1;
                        } else {
                            dp[i][j] += dp[i-1][j]/2;
                        }
                    }
                }

                if (j-1 >= 0) {
                    if (dp[i][j-1] % 2 == 0) {
                        dp[i][j] += dp[i][j-1]/2;
                    } else {
                        if (map[i][j-1] == 0) {
                            dp[i][j] += dp[i][j-1]/2;
                        } else {
                            dp[i][j] += dp[i][j-1]/2 + 1;
                        }
                    }
                }
            }
        }

        for (int i = 0; i < H; i++) {
            for (int j = 0; j < W; j++) {
                if (dp[i][j] % 2 == 1) {
                    map[i][j] ^= 1;
                }
            }
        }

        int i=0;
        int j=0;
        while (i < H && j < W) {
            if (map[i][j] == 0) i+=1;
            else j += 1;
        }

        System.out.println((i+1) + " " + (j+1));
    }

}