import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		// 0으로 시작 X, 1이 두번 연속 나타나지 않음
		// 1: 1, 2: 10, 3: 101, 100, 4: 1010, 1000, 1001, 5: 10101, 10100, 10001, 10000, 10010
		// 0으로 끝나는건 +2, 1로 끝나는건 +1
		
		long[] dp = new long[N+1];
		
		if(N == 1) {
			System.out.println(1);
		} else {
			dp[1] = 1;
			dp[2] = 1;
			for (int i = 3; i <= N; i++) {
				dp[i] = dp[i-2] + dp[i-1];
			}
			
			System.out.println(dp[N]);
		}
		
		
		
		
		
	} 
	
	
}
