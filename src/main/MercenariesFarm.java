package main;

public class MercenariesFarm {

	public MercenariesFarm() {

		waitClickOnceImagePrecision(ImagePrecision.CHOOSE_BOUNTY);
		waitClickOnceImagePrecision(ImagePrecision.CHOOSE_PARTY);
		waitClickOnceImagePrecision(ImagePrecision.PLAY);
		waitClickOnceImagePrecision(ImagePrecision.PLAYED_03);
		waitClickOnceImagePrecision(ImagePrecision.FIGHT_GREEN);

	}

	private void waitClickOnceImagePrecision(ImagePrecision imagePrecision) {

		System.out.println(imagePrecision);
		System.out.println("searching for image");

		long start = System.currentTimeMillis();

		while (!imagePrecision.isOnScreen())
			Sleep.sleep();

		long end = System.currentTimeMillis();
		System.out.println("time passed - " + (end - start) + "ms");

		imagePrecision.clickOnce();

	}

	public static void main(String[] args) {
		new MercenariesFarm();
	}

}
