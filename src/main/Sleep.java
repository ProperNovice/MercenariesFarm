package main;

public class Sleep {

	private static long sleepTime = 500;

	public static void sleep() {
		try {
			Thread.sleep(sleepTime);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
