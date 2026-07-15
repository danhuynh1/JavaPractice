import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Given an array of strings strs, group all anagrams together into sublists.
 * You may return the output in any order.
 * 
 * An anagram is a string that contains the exact same characters as another
 * string, but the order of the characters can be different.
 */
public class GroupAnagrams {
	public static void main(String args[]) {

	}

	public List<List<String>> groupAnagrams(List<String> strings) {
		Map<String, List<String>> answer = new HashMap<>();

		for (String string : strings) {
			int[] count = new int[26];
			for (char c : string.toCharArray()) {
				count[c - 'a']++;
			}

			String key = Arrays.toString(count);
			if (!answer.containsKey(key)) {
				answer.put(key, new ArrayList<String>());
			}
			answer.get(key).add(string);
		}
		return new ArrayList<>(answer.values());
	}
}
