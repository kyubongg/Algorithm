import java.io.*;
import java.util.*;

public class Main {
    static int answer;
    static List<Integer>[] arr;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        /**
         * 1자리 : 9개
         * 2자리 : 10~99 90개
         * 3자리 : 100 ~ 999 900개
         * 4자리 : 1000 ~ 9999 9000개
         *
         * N자리 수면 9 * 10의 N-1제곱개의 수임
         * 99자리까지니까 최대 9 * 10의 98 제곱개의 반복횟수
         *
         * 각 자리수의 양옆이 자기와 1차이면 계단수이고 count++
         *
         *
         */

        int N = Integer.parseInt(br.readLine());
        long[][] dp = new long[N+1][10];

        for (int i = 1; i < 10; i++) {
            dp[1][i] = 1;
        }

        for (int n = 2; n <= N; n++) {
            for (int i = 0; i < 10; i++) {
                if (i == 0) dp[n][i] = dp[n-1][i+1];
                else if (i == 9) dp[n][i] = dp[n-1][i-1];
                else dp[n][i] = (dp[n-1][i+1] + dp[n-1][i-1]) % 1000000000;
            }
        }

        long answer = 0;
        for (int i = 0; i < 10; i++) {
            answer = (answer + dp[N][i]) % 1000000000;
        }

        System.out.println(answer);
    }
}