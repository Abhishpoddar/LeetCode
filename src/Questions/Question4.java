package Questions;
//4. Median of Two Sorted Arrays
public class Question4 {
	
	public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
		
		int [] nums = new int [nums1.length +nums2.length];
		
		
		int i=0;
		int j=0;
		int k=0;
		
		while(i<nums1.length && j<nums2.length) {
			if(nums1[i]<=nums2[j]) {
				nums[k++]=nums1[i++];
			}
			else {
				nums[k++]=nums2[j++];	
			}
		}
		
		while(i<nums1.length) {
			nums[k++]=nums1[i++];
		}
		
		while(j<nums2.length) {
			nums[k++]=nums2[j++];
		}
		
	return nums.length%2!=0 ? nums[nums.length/2] : (nums[nums.length/2-1]+nums[nums.length/2])/2.0; 	
	}
	
	public static void main(String[] args) {
		
		int [] nums1 = {1,3,5};
		int [] nums2 = {2,4,6};
		
		System.out.println(findMedianSortedArrays(nums1, nums2));
	}

}
