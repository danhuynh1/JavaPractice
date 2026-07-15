import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WindowMaster {

	public static void main(String args[]) {

//		float areaOfWindow = 0;
//		float cost;
//		float perimeterOfWindow = 0;
//
//		float height;
//		float width;
//		Scanner scanner = new Scanner(System.in);
//
//		int numberWindows = getIntFromUser(scanner, "num windows");
//
//		for (int i = 0; i < numberWindows; i++) {
//			height = getFloatFromUser(scanner, "Height : ");
//			width = getFloatFromUser(scanner, "Width : ");
//			areaOfWindow += height * width;
//			perimeterOfWindow += 2 * (height + width);
//
////			totalAreaOfWindow+= areaOfWindow;
//		}
////		areaOfWindow = height * width;
////		perimeterOfWindow = 2 * (height + width);
//
//		cost = ((3.50f * areaOfWindow) + (2.25f * perimeterOfWindow));
//
////		System.out.println("Window height = " + height);
////		System.out.println("Window width = " + width);
//		System.out.println("Window area = " + areaOfWindow);
//		System.out.println("Window perimeter = " + perimeterOfWindow);
//		System.out.println("Total Cost =  " + cost);

		int myInt[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		list.add(13);

		String myString = "hello";
		myString.length();
		
		String myStrings[] = {"a","b","c"};
		int l = myStrings.length;
		
		System.out.println(list.size());
	}

	public static float getFloatFromUser(Scanner sc, String prompt) {
		float value;
		do {
			System.out.println(prompt);
			try {
				value = Float.parseFloat(sc.nextLine());
				if (value < 0) {
//					throw new NumberFormatException("negative value");
					NumberFormatException e = new NumberFormatException();
					throw e;
				}
				break;
			} catch (NumberFormatException e1) {

				System.out.println(e1.getMessage());
			}
		} while (true);
		return value;
	}

	public static int getIntFromUser(Scanner sc, String prompt) {
		int value;
		do {
			System.out.printf("Please enter %s: ", prompt);
			try {
				value = Integer.parseInt(sc.nextLine());
				if (value < 0) {
					throw new NumberFormatException();
				}
				break;

			} catch (NumberFormatException ex) {
				System.out.println("Please input a correct value.");
			}
		} while (true);
		return value;
	}

}
