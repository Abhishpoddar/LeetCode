package Questions;

import java.util.*;
//20. Valid Parentheses
public class Question20 {

	public static boolean isValid(String str) {
		
		Stack<Character> stack = new Stack<>();

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (ch == '(' || ch == '{' || ch == '[') {// Case 1 :- for opening insertion
				stack.push(ch);
			} 
			else {

				if (stack.size() == 0) {//Case 2 :- when closing is more
					return false;
				}
				
				if(stack.peek()=='(' && ch==')'||//Case 3 :- Matching case
				   stack.peek()=='{' && ch=='}'||
				   stack.peek()=='[' && ch==']') {
					stack.pop();
				}
				else {
					return false;//Case 4 :- Mismatch
				}
			}
		}
	return stack.size()==0;	

	}

	public static void main(String[] args) {

		String str = "{[{]}";
		
		System.out.println(isValid(str));

	}

}
