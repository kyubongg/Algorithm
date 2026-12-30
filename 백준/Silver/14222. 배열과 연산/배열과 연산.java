import java.util.*;
import java.io.*;

public class Main {

    static int min;    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        // A에 있는 수 중 하나를 골라서 K를 더하는 연산을 하고싶은만큼 할 수 있다.

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] input = new int[51];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            input[Integer.parseInt(st.nextToken())]++;
        }

        /**
         * K를 더하는 연산만 할 수 있음
         *
         * 현재 존재하는 수들이 뭔지 파악
         * 존재하는 수들 중 개수가 2개 이상인 수만 연산 가능
         *
         * 1부터 N까지 진행
         * i + K 칸이 0일 때 i가 2 이상이면 i에서 하나 깍고 준다.
         */

        // i: 배열 순회 변수
        for (int i = 1; i <= N - K; i++) {

            for (int j = i; j <= N; j += K) {
                if (i == j) continue;

                if (input[i] >= 2 && input[j] == 0) {
                    input[i]--;
                    input[j]++;
                }
            }
        }


        boolean isPossible = true;
        for (int i = 1; i <= N; i++) {
            if (input[i] == 0) {
                isPossible = false;
            }
        }

        if (isPossible) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }


    }


}
