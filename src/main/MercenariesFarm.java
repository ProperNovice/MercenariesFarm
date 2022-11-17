package main;

public class MercenariesFarm {

	public MercenariesFarm() {

		waitClickOnce(ImageAction.INSTANCE);

	}

	private void waitClickOnce(ImageAction... imageActionList) {

		ImageAction imageActionFound = null;
		boolean imageFound = false;

		while (!imageFound) {

			for (ImageAction imageAction : imageActionList) {

				if (!imageAction.isOnScreen())
					continue;

				imageActionFound = imageAction;
				imageFound = true;

			}

		}

		imageActionFound.clickOnce();

	}

	public static void main(String[] args) {
		new MercenariesFarm();
	}

}
