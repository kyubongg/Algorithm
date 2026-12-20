import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		Queue<Integer> q = new ArrayDeque<>();
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			q.offer(Integer.parseInt(st.nextToken()));
		}
		
		/**
		 * 스택을 이용한다.
		 * 
		 * 어느곳으로 갈지 판정은 이전에 라인을 넘은 사람의 숫자를 기준으로 한다.
		 * 
		 * 현재 줄선 사람의 번호가 라인을 넘은 사람의 번호 + 1과 같으면 통과 아니면 옆공간
		 * but 옆공간에 서있는 사람이 + 1 값과 같으면 그곳에 서있던 사람이 감
		 * 
		 */
		
		int num = 0; // 통과한 사람의 번호
		Stack<Integer> stack = new Stack<>();
		while(!q.isEmpty()) {
			
			int curr = q.poll();
			
			while(!stack.isEmpty() && stack.peek() == num + 1) {
				num = stack.pop();
			}
			
			if (curr == num + 1) {
				num = curr;
			} else {
				stack.push(curr);
			}
			
		}
		
		while(!stack.isEmpty() && stack.peek() == num + 1) {
			num = stack.pop();
		}
		
		if (stack.isEmpty()) System.out.println("Nice");
		else System.out.println("Sad");
		
	} 
	
	
}
