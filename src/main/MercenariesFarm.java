package main;

public class MercenariesFarm {

	public MercenariesFarm() {

		ImageAction.CLOSE_PROJECTS.isOnScreen();
		ImageAction.CLOSE_PROJECTS.clickDouble();
		ImageAction.CLOSE_PROJECTS.clickDouble();

	}

	public static void main(String[] args) {
		new MercenariesFarm();
	}

}
