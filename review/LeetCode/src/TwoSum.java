
import java.util.Arrays;
import java.util.HashMap;

/*
 * Given an array of integers nums and an integer target, 
 * return the indices i and j such that nums[i] + nums[j] == target and i != j.

You may assume that every input has exactly one pair of indices i and j that satisfy the condition.
Return the answer with the smaller index first.
 */
public class TwoSum {
	public static void main(String args[]) {
		int[] nums = { 3, 4, 5, 6 };
		int target = 7;
		System.out.println(Arrays.toString(twoSum(nums, target)));
	}

	// Put all values into a hashmap, check if target - value in hashmap exists

	public static int[] twoSum(int[] nums, int target) {

		HashMap<Integer, Integer> myValues = new HashMap<>();

		for (int i = 0; i < nums.length; i++) {
			int currentNum = nums[i];
			int difference = target - currentNum;

			if (myValues.containsKey(difference)) {
				return new int[] { myValues.get(difference), i };
			}

			myValues.put(currentNum, i);
		}
		return new int[] {};
	}
}
