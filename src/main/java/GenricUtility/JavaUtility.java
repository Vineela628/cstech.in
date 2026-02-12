package GenricUtility;

import java.util.Random;

public class JavaUtility {

	public int generateRandomNumbers(int bound) {
		return new Random().nextInt(bound);
	}
}
