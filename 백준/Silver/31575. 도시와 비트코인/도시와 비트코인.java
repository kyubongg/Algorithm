import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[M][N];
		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < N; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		// 0,0 -> M,N
		Queue<int[]> q = new ArrayDeque<>();
		boolean[][] visited = new boolean[M][N];
		
		q.offer(new int[] {0, 0});
		visited[0][0] = true;
		int[][] drc = {{0, 1}, {1, 0}};
		
		while(!q.isEmpty()) {
			
			int[] curr = q.poll();
			
			for (int i = 0; i < 2; i++) {
				int nr = curr[0] + drc[i][0];
				int nc = curr[1] + drc[i][1];
				
				if (nr >= 0 && nr < M && nc >= 0 && nc < N && !visited[nr][nc] && map[nr][nc] == 1) {
					q.offer(new int[] {nr, nc});
					visited[nr][nc] = true;
				}
			}
			
		}
		
		if(visited[M-1][N-1]) System.out.println("Yes");
		else System.out.println("No");
		
	} 
	
	
}
