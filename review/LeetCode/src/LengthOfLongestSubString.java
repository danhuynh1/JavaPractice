import java.util.HashSet;

public class LengthOfLongestSubString {
	public static int lengthOfLongestSubString(String s) {
		HashSet<Character> charSet = new HashSet<>();
		int response = 0;
		int l = 0, length = 0;
		for (int r = 0; r < s.length(); r++) {
			while (charSet.contains(s.charAt(r))) {
				charSet.remove(s.charAt(r));
				length++;
			}
			charSet.add(s.charAt(r));
			response = Math.max(response, r - l + 1);
		}
		return response;
	}
}
