package main;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.InputEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public enum ImageAction {

	CHOOSE_BOUNTY("choose bounty");

	private BufferedImage bufferedImage, screenImage;
	private Robot robot;
	private Rectangle screenRectangle = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
	private Vector2 topLeftVector, centerVector;
	private long millis = 100;

	private ImageAction(String fileName) {
		create(fileName);
	}

	public void moveToCenter() {
		this.robot.mouseMove(this.centerVector.x, this.centerVector.y);
	}

	private void resetCursor() {
		this.robot.mouseMove(0, 0);
	}

	public void clickOnce() {

		System.out.println("click once - " + this);
		clickSleep();

	}

	public void clickDouble() {

		System.out.println("click double - " + this);
		clickSleep();
		clickSleep();

	}

	private void clickSleep() {

		Sleep.sleep(this.millis);
		moveToCenter();
		this.robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		this.robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

		Sleep.sleep(this.millis);
		resetCursor();

	}

	public boolean isOnScreen() {

		this.screenImage = this.robot.createScreenCapture(this.screenRectangle);

		boolean imageFound = false;

		for (int x = 0; x < this.screenImage.getWidth(); x++)
			for (int y = 0; y < this.screenImage.getHeight(); y++)
				if (imageMatch(x, y))
					imageFound = true;

		System.out.println("searching for image");
		System.out.println(this);
		System.out.println("found - " + imageFound);
		System.out.println();

		return imageFound;

	}

	private boolean imageMatch(int pointX, int pointY) {

		for (int x = 0; x < this.bufferedImage.getWidth(); x++)
			for (int y = 0; y < this.bufferedImage.getHeight(); y++) {

				int xScreen = pointX + x, yScreen = pointY + y;

				if (xScreen == this.screenImage.getWidth()
						|| yScreen == this.screenImage.getHeight())
					return false;

				if (this.bufferedImage.getRGB(x, y) != this.screenImage.getRGB(xScreen, yScreen))
					return false;

			}

		this.topLeftVector = new Vector2(pointX, pointY);
		this.centerVector = new Vector2(this.topLeftVector.x + this.bufferedImage.getWidth() / 2,
				this.topLeftVector.y + this.bufferedImage.getHeight() / 2);

		return true;

	}

	private void create(String filePath) {

		filePath = "src/images/" + filePath + ".png";

		try {
			this.bufferedImage = ImageIO.read(new File(filePath));
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			this.robot = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
		}

	}

}
