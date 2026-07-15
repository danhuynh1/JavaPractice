import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
	public static void main(String args[]) {
		System.out.println(fizzBuzz(3));
	}

	public static List<String> fizzBuzz(int n) {
		List<String> answers = new ArrayList<>();
		for (int i = 1; i <= n; i++) {
			StringBuilder answer = new StringBuilder();
			if (i % 3 == 0) {
				answer.append("Fizz");
			}
			if (i % 5 == 0) {
				answer.append("Buzz");
			}
			if (answer.toString().isEmpty()) {
				answer.append(i);
			}
			answers.add(answer.toString());
		}
		return answers;
	}
}
