import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		// 00이나 1만 사용 가능함
		// 1자리 : 1, 2자리 : 00, 11, 3자리 : 001, 100, 111
		// 바로 앞에꺼 + 두번째 앞에꺼
		long[] dp = new long[N+1];
		
		if(N == 1) {
			System.out.println(1);
		} else {
			dp[1] = 1;
			dp[2] = 2;
			for (int i = 3; i <= N; i++) {
				dp[i] = (dp[i-2] + dp[i-1]) % 15746;
			}
			
			System.out.println(dp[N]);
		}
		
		
		
		
		
	} 
	
	
}
