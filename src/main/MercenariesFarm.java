package main;

public class MercenariesFarm {

	public MercenariesFarm() {

//		waitClickOnceImageAction(ImageAction.CHOOSE_BOUNTY);
		waitClickOnceImagePrecision(ImagePrecision.CHOOSE_BOUNTY);
		waitClickOnceImagePrecision(ImagePrecision.CHOOSE_PARTY);
		waitClickOnceImagePrecision(ImagePrecision.PLAY);

	}

	private void waitClickOnceImageAction(ImageAction imageAction) {

		while (!imageAction.isOnScreen())
			Sleep.sleep();

		imageAction.clickOnce();

	}

	private void waitClickOnceImagePrecision(ImagePrecision imagePrecision) {

		while (!imagePrecision.isOnScreen())
			Sleep.sleep();

		imagePrecision.clickOnce();

	}

	public static void main(String[] args) {
		new MercenariesFarm();
	}

}
