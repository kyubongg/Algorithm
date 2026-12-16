import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		// 앞뒤로 넣을 수 있어야하고 LIFO 형식으로 만들어야함.
		
		/**
		 * LIFO 자료구조는 stack이 있음
		 * Deque로 하면 될것같음
		 * 
		 */
		
		Deque<String[]> deque = new ArrayDeque();
		
		StringTokenizer st;
		int dequeNum = 0;
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			
			int num = Integer.parseInt(st.nextToken());
			
			// 앞에 넣음
			if (num == 1) {
				String alphabet = st.nextToken();
				deque.offerFirst(new String[] {alphabet, String.valueOf(i)});
				dequeNum = 1;
			} 
			// 뒤에 넣음
			else if (num == 2){
				String alphabet = st.nextToken();
				deque.offerLast(new String[] {alphabet, String.valueOf(i)});
				dequeNum = 2;
			} else {
				
				if (deque.isEmpty()) continue;
				else {
					
					int first = Integer.parseInt(deque.peekFirst()[1]);
					int second = Integer.parseInt(deque.peekLast()[1]);
					
					if (first > second) deque.pollFirst();
					else deque.pollLast();
				}
				
			}
			
		}
		
		if (deque.isEmpty()) System.out.print(0);
		else {
			StringBuilder sb = new StringBuilder();
			while(!deque.isEmpty()) {
				sb.append(deque.pollFirst()[0]);
			}
			
			
			System.out.println(sb.reverse().toString());
		}
		
	} 
	
	
}
