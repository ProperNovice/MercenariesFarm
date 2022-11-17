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

public enum ImagePrecision {

	CHOOSE_BOUNTY("choose bounty", 1861, 1055), CHOOSE_PARTY("choose party", 1753, 1124),
	PLAY("play", 1878, 1053);

	private BufferedImage bufferedImage, screenImage;
	private Robot robot;
	private Rectangle screenRectangle = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
	private Vector2 topLeftImage, centerImage;
	private long millis = 100;
	private double precision = 80, totalPixels;

	private ImagePrecision(String fileName, int topLeftX, int topLeftY) {

		fileName = "src/images/" + fileName + ".png";

		try {
			this.bufferedImage = ImageIO.read(new File(fileName));
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			this.robot = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
		}

		this.topLeftImage = new Vector2(topLeftX, topLeftY);
		this.totalPixels = this.bufferedImage.getWidth() * this.bufferedImage.getHeight();

	}

	public void moveToCenter() {
		this.robot.mouseMove(this.centerImage.x, this.centerImage.y);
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
		System.out.println();

	}

	public boolean isOnScreen() {

		this.screenImage = this.robot.createScreenCapture(this.screenRectangle);

		System.out.println("searching for image");
		System.out.println(this);

		boolean imageFound = imageMatch();

		System.out.println("found - " + imageFound);
		System.out.println();

		this.centerImage = new Vector2(this.topLeftImage.x + this.bufferedImage.getWidth() / 2,
				this.topLeftImage.y + this.bufferedImage.getHeight() / 2);

		return imageFound;

	}

	private boolean imageMatch() {

		double nonAccuratePixels = 0;
		double maxNonAccuratePixels = (100 - this.precision) * this.totalPixels / 100;

		for (int x = 0; x < this.bufferedImage.getWidth(); x++)
			for (int y = 0; y < this.bufferedImage.getHeight(); y++) {

				int xScreen = this.topLeftImage.x + x, yScreen = this.topLeftImage.y + y;

				if (this.bufferedImage.getRGB(x, y) != this.screenImage.getRGB(xScreen, yScreen))
					nonAccuratePixels++;

				if (nonAccuratePixels < maxNonAccuratePixels)
					continue;

				return false;

			}

		double presicionPercentage = (this.totalPixels - nonAccuratePixels) * 100
				/ this.totalPixels;
		System.out.println("precision - " + presicionPercentage);

		return presicionPercentage >= this.precision;

	}

}
