import java.util.*;
import java.io.*;


class Main {
	
	public static void main(String[] args) throws IOException{
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	
    	
    	while(true) {
    		String input = br.readLine();
    		
    		// 0 입력시 종료
    		if (input.equals("0")) break;
    		
    		char[] current = input.toCharArray();
    		int answer = 0;
    		
    		while(true) {
    			
    			int left = 0;
    			int right = current.length - 1;
    			
    			
    			boolean isEqual = true;
    			while (left < right) {
    				if (current[left] != current[right]) {
    					isEqual = false;
    					break;
    				}
    				
    				left++;
    				right--;
    			}
    			
    			if(isEqual) break;
    			
    			answer++;
    			int idx = current.length - 1;
                while (idx >= 0) {
                    if (current[idx] < '9') {
                        current[idx]++; // '0'~'8'이면 1만 더하고 올림 끝
                        break;
                    } else {
                        current[idx] = '0'; // '9'면 '0'으로 만들고 앞자리로 올림 전파
                        idx--;
                    }
                }
    		}
    		
    		System.out.println(answer);
    		
    		
    	}
    	
    	
    	
    	
    	
    }
    
}