package Questions;

public class Question2256 {

	public static void main(String[] args) {

		int[] nums = { 2,5,3,9,5,3 };

		long sum = 0;

		for (int elem : nums) {
			sum += elem;
		}

		long currentSum = 0;
		long minSum = Integer.MAX_VALUE;

		int index = -1;

		for (int i = 0; i < nums.length; i++) {
			
			currentSum += nums[i];

			long leftAvg = currentSum / (i + 1);
				
			long rightAvg=0;
			
			if (i != nums.length - 1) {
				rightAvg =(sum- currentSum )/ (nums.length - (i + 1));
			}
			
			long average = Math.abs(rightAvg-leftAvg);
			
			if (minSum > average) {
				minSum = average;
				index = i;
			}

		}

		System.out.println(index);
	}

}
