package main;

public class MercenariesFarm {

	public MercenariesFarm() {

		waitClickOnce(ImageAction.CHOOSE_BOUNTY);

	}

	private void waitClickOnce(ImageAction imageAction) {

		while (!imageAction.isOnScreen())
			Sleep.sleep();

		imageAction.clickOnce();

	}

	public static void main(String[] args) {
		new MercenariesFarm();
	}

}
