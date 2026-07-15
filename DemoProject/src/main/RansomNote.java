package main;

import java.util.HashMap;

public class RansomNote {
	public static void main(String args[]) {
			
		String ransomNote = "Hello World";
		String secondString = "Hello Worldd";
		
		System.out.println(canWriteRansomNote(ransomNote,secondString));
	}

	public static boolean canWriteRansomNote(String a, String b) {
		a= a.toLowerCase();
		b= b.toLowerCase();
		
		HashMap<Character, Integer> countMap = new HashMap<>();

		for (Character c : a.toCharArray()) {
			if (countMap.containsKey(c)) {
				countMap.put(c, countMap.get(c) + 1);
			} else {
				countMap.put(c, 1);
			}
		}

		for (Character c : b.toCharArray()) {
			if (!countMap.containsKey(c)) {
				return false;
			} else {
				if (countMap.get(c) == 0) {
					return false;
				}
			}
			countMap.put(c, countMap.get(c) - 1);
		}
		return true;
	}
}
