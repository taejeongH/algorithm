import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main{

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int l = 0;
        int r = 1_000_000_000;
        while (l < r) {
            int mid = (l+r)/2;
            long cur = getCount(mid, arr);
            long nxt = getCount(mid+1, arr);

            if (cur < nxt) {
                r = mid;
            } else {
                l = mid+1;
            }
        }
        System.out.println(getCount(l, arr));
    }

    static long getCount(int mid, int[] arr) {
        long cur = 0;
        long cnt = 0;
        for (int i=0; i<arr.length; i++) {
            cnt += Math.abs(arr[i]-cur);
            cur += mid;
        }
        return cnt;
    }

}