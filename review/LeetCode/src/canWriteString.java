import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class canWriteString {
	public static void main(String args[]) {
		System.out.println(canWrite("testing", "gnittt"));
	}

	/*
	 * Returns if secondString can be made with characters from firstString.
	 */
	public static boolean canWrite(String firstString, String secondString) {
		HashMap<Character, Integer> characterCount = new HashMap<>();

		for (Character c : firstString.toCharArray()) {
			if (characterCount.containsKey(c)) {
				characterCount.put(c, characterCount.get(c) + 1);
			} else {
				characterCount.put(c, 1);
			}
		}
		for (Character c : secondString.toCharArray()) {
			if (!characterCount.containsKey(c)) {
				return false;
			} else {
				if (characterCount.get(c) == 0) {
					return false;
				}
				characterCount.put(c, characterCount.get(c) - 1);
			}
		}

		int[] myIntArray = { 1, 2, 3, 4 };
//		List<Integer> list = new ArrayList<>();
//		list = Arrays.asList(myIntArray);
		List<Integer> x = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
		Arrays.stream(myIntArray).boxed().collect(Collectors.toList());
		return true;
	}
}
