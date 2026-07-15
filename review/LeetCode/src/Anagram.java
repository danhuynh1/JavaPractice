
import java.util.HashSet;

/*
 * Given two strings s and t, return true if the two strings are anagrams of each other, otherwise return false.
	An anagram is a string that contains the exact 
	same characters as another string, but the order of the characters can be different.
 */
public class Anagram {
	public static void main(String args[]) {
		String s = "ccaearr";
		String t = "racecar";
		System.out.println(isValidAnagram(s, t));
	}

	public static boolean isValidAnagram(String s, String t) {
		s = s.toLowerCase();
		t = t.toLowerCase();
		int[] uniqueValues = new int[26];
		if (s.length() != t.length())
			return false;

		for (int i = 0; i < s.length(); i++) {
			uniqueValues[s.charAt(i) - 'a']++;
			uniqueValues[t.charAt(i) - 'a']--;
		}
		for (int n : uniqueValues) {
			if (n != 0) {
				return false;
			}
		}
		return true;
	}
}
