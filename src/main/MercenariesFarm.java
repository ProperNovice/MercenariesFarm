package main;

public class MercenariesFarm {

	public MercenariesFarm() {

		waitClickOnceImagePrecision(ImagePrecision.CHOOSE_BOUNTY);
		waitClickOnceImagePrecision(ImagePrecision.CHOOSE_PARTY);
		waitClickOnceImagePrecision(ImagePrecision.PLAY);
		waitClickOnceImagePrecision(ImagePrecision.PLAYED_03);

	}

	private void waitClickOnceImagePrecision(ImagePrecision imagePrecision) {

		System.out.println("searching for image");
		System.out.println(imagePrecision);

		while (!imagePrecision.isOnScreen())
			Sleep.sleep();

		imagePrecision.clickOnce();

	}

	public static void main(String[] args) {
		new MercenariesFarm();
	}

}
