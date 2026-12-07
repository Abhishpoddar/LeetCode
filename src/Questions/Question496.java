package Questions;

import java.util.*;

public class Question496 {
	
	 public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
		 
		 Map<Integer,Integer>map = new HashMap<>();
		 
		 Stack<Integer>stack = new Stack<>();
		 
		 for(int i=nums2.length-1 ; i>=0 ; i--) {
			 
			 while(stack.size()>0 && stack.peek()<=nums2[i]) {
				 stack.pop();
			 }
			 
			 if(stack.size()==0) {
				 map.put(nums2[i], -1);
			 }
			 else {
				 map.put(nums2[i], stack.peek());
			 }
		
			 
		  stack.push(nums2[i]);
		 }
		 
		 
		 int [] result = new int [nums1.length];
		 
		 for(int i=0 ; i<nums1.length ; i++) {
			 result[i]=map.get(nums1[i]);
		 }
	  return result;      
	 }
	 
	 public static void main(String[] args) {
		 
		 int [] nums1 = {4,1,2};
		 int [] nums2= {1,3,4,2};
		 
		 int [] result = nextGreaterElement(nums1, nums2);
		 
		 System.out.println(Arrays.toString(result));
		
	}

}
