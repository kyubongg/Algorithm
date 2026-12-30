import java.util.*;
import java.io.*;

public class Main {

	static class Score {
		int A;
		int B;
		int count;
		
		Score(int A, int B, int count) {
			this.A = A;
			this.B = B;
			this.count = count;
		}
	}
    static int min;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        /**
         * 1차: 반복횟수가 곱하기 2씩 늘어나서 메모리 초과 오류가 나옴
         * 
         * 2차: 메모리 양을 줄여보기. how? 클래스로 만들어보자. 내가 알기론 클래스가 배열보다 메모리를 덜 쓴다. 결과: 똑같이 메모리 초과함
         * 
         * 3차: 가지치기를 해야할것 같음. A가 B보다 커지면 안넣는걸로
         */
        int N = Integer.parseInt(br.readLine());
        for (int n = 0; n < N; n++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            System.out.println(bfs(A, B));

        }

    }


    
    static int bfs(int A, int B) {

        Queue<int[]> q = new ArrayDeque();
        q.add(new int[]{A, B, 0});

        while(!q.isEmpty()) {
            int[] curr = q.poll();

            int aScore = curr[0];
            int bScore = curr[1];
            int count = curr[2];

            if (aScore == bScore) return count;

            // 엄청난 연속 발차기
            if (aScore * 2 <= bScore + 3)  q.add(new int[] {aScore * 2, bScore + 3, count + 1});
            
            // 연속 발차기
            if (aScore + 1 <= bScore)  q.add(new int[] {aScore + 1, bScore, count + 1});
        }

        return 0;

    }

}