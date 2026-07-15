import java.util.HashSet;

/*
 * Given an integer array nums, return true if any value appears at least twice in the array,
 * and return false if every element is distinct.
 */
public class containsDuplicate {
	public static void main(String args[]) {
		int[] values = { 1, 2, 3, 4, 5 };
		System.out.println(hasDuplicate(values));
	}

	// Create a HashSet, add nums into set, if n exists in HashSet, return false.
	public static boolean hasDuplicate(int[] nums) {
		HashSet<Integer> uniqueNums = new HashSet<>();

		for (int n : nums) {
			if (uniqueNums.contains(n)) {
				return true;
			}
			uniqueNums.add(n);
		}
		return false;
	}
}
