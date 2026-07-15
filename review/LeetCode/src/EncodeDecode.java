import java.util.ArrayList;
import java.util.List;


//Go thorugh each string, append to a single string in pattern {lengthOfString}{delimiter}{actualString}
public class EncodeDecode {
	public static String encode(List<String> strings) {
		StringBuilder response = new StringBuilder();

		for (String s : strings) {
			response.append(s.length()).append("#").append(s);
		}
		return response.toString();
	}

//Iterate through each character in the string with 2 pointers
	// Move second pointer Find the delimiter character, then get the length of the string between the two pointers
	// move first pointer to length of string + 1 (delimiter)
	// get string, add to list
	public static List<String> decode(String encoded) {
		List<String> response = new ArrayList<>();
		int i = 0;
		while (i < encoded.length()) {
			int j = i;
			while (encoded.charAt(j) != '#') {
				int length = Integer.valueOf(encoded.substring(i, j));
				i = j + 1 + length;
			}
			response.add(encoded.substring(j + 1, i));
		}
		return response;
	}
}
