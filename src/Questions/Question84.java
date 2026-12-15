package Questions;
import java.util.*;
class Question84 {

	public static int largestRectangleArea(int[] heights) {
		
		Stack<Integer> stack = new Stack<>();
		
		int [] left = new int [heights.length];//Left smaller
		
		for(int i=0 ; i<heights.length ; i++) {
			while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]) {
				stack.pop();
			}
			
			left[i]=stack.isEmpty() ? -1 : stack.peek();
			stack.push(i);
		}
		
		
		while(!stack.isEmpty()) {
			stack.pop();
		}
		  
		int [] right = new int [heights.length];//right smaller
		for(int i=heights.length-1 ; i>=0 ; i--) {
			while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]) {
				stack.pop();
			}
			
			right[i]=stack.isEmpty() ? heights.length : stack.peek();
			stack.push(i);
		}
		
		
		int area=0;
		
		for(int i=0 ; i<heights.length ; i++) {
			int currentArea = heights[i]*(right[i]-left[i]-1);
			area=Math.max(area, currentArea);
		}
	return area;	
	}

	public static void main(String[] args) {

		int[] nums = { 2, 1, 5, 6, 2, 3 };
		
		System.out.println(largestRectangleArea(nums));

	}

}
