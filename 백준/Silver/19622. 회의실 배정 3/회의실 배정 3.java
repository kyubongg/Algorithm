import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		// 자기 바로 앞뒤만 보면 됨 (문제 조건에서 K 회의는 K-1 회의와 K+1 회의 두개와만 시간이 겹친다고 되어있기때문)
		int N = Integer.parseInt(br.readLine());
		
		int[] max = new int[N];
		 
		for (int i = 0; i < N; i++) {
			String[] input = br.readLine().toString().split(" ");
			max[i] = Integer.parseInt(input[2]); 
		}
		
		if (N == 1) {
			System.out.println(max[0]);
		}else {
			int[] dp = new int[N];
			dp[0] = max[0];
			dp[1] = Math.max(max[0], max[1]);
			
			for (int i = 2; i < N; i++) {
				dp[i] = Math.max(dp[i-2] + max[i], dp[i-1]);
			}
			
			System.out.println(dp[N-1]);
			
		}
		
		
	} 
	
	
}
