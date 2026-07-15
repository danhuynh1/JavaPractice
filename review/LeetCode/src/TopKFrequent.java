import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequent {
	public static void main(String args[]) {

	}

	/*
	 * Given an integer array nums and an integer k, return the k most frequent
	 * elements within the array.
	 * 
	 * The test cases are generated such that the answer is always unique.
	 * 
	 * You may return the output in any order.
	 */
	public static int[] topKFrequent(int[] nums, int k) {
		//Build a HashMap where The keys are the unique numbers in the given int array,
		//The Values are their number of occurences
		HashMap<Integer, Integer> countMap = new HashMap<>();
		
		//Build a List where each index will be the number of occurences 
		//and the value is how many numbers have that frequency
		List<Integer>[] frequency = new List[nums.length + 1];

		for (int i = 0; i < frequency.length; i++) {
			frequency[i] = new ArrayList<>();
		}

		for (int n : nums) {
			countMap.put(n, countMap.getOrDefault(n, 0) + 1);
		}
		
		for (Map.Entry<Integer, Integer> mapEntry : countMap.entrySet()) {
			frequency[mapEntry.getValue()].add(mapEntry.getKey());
		}
		
		//Returning an array of size K of the Top K most Frequent
		int[] response = new int[k];
		int index = 0;
		for (int i = frequency.length - 1; i > 0 && index < k; i--) {
			for (int n : frequency[i]) {
				response[index++] = n;
				if (index == k) {
					return response;
				}
			}
		}
		return response;
	}
}
