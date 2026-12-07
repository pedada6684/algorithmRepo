import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        long[] arr = new long[N];
        long e = 0;
        for (int i = 0; i < N ; i++) {
            arr[i] = Long.parseLong(st.nextToken());
            e = Math.max(e, arr[i]);
        }
        st = new StringTokenizer(br.readLine());
        long ans =  Long.parseLong(st.nextToken());

        long s = 0;

        while (e>=s){
            long mid = (s+e)/2;
            if(bs(arr, mid, ans)){
                s = mid+1;
            }else{
                e = mid-1;
            }
        }

        System.out.println(e);
    }
    public static boolean bs(long[] arr, long mid, long ans){
        long sum = 0;
        for (long l : arr) {
            sum += Math.min(l, mid);
        }

        return sum <= ans;
    }
}
