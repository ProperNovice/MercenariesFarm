package main;

public class Sleep {

	private static long sleepTime = 500;

	public static void sleep(long duration) {

		try {
			Thread.sleep(duration);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	public static void sleep() {
		sleep(sleepTime);
	}

}
