package Questions;

import java.util.*;

public class Question901 {
	
	public static void main(String[] args) {
		
		int [] price= {100, 80, 60, 70, 60, 75, 85};
		
		int [] result = new int [price.length];
		
		Stack<Integer> stack = new Stack<>();
		
		for(int i=0 ; i<price.length ; i++) {
			
			while(stack.size()>0 && price[stack.peek()]<=price[i]) {
				stack.pop();
			}
			
			if(stack.isEmpty()) {
				result[i]=i+1;
			}
			else {
				result[i]=i-stack.peek();
			}
		stack.push(i);	
		}
		
		
		for(int elem : result) {
			System.out.println(elem);
		}
		
	}

}
