import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		
		
		// 두 수를 m번 더해서 더한 수를 해당 칸에 저장한 후 가장 작은 합을 구하는 문제
		// 우선순위 큐를 쓰면 될것같음
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		PriorityQueue<Long> pq = new PriorityQueue<>();
		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			pq.offer(Long.parseLong(st.nextToken()));
		}
		
		for (int i = 0; i < M; i++) {
			long first = pq.poll();
			long second = pq.poll();
			
			long sum = first + second;
			
			pq.offer(sum);
			pq.offer(sum);
		}
		
		long min = 0;
		while(!pq.isEmpty()) {
			min += pq.poll();
		}
		
		System.out.println(min);
	} 
	
	
}
