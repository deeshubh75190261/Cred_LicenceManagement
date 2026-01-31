package com.credentek.fantailp.util;

import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.controller.UserLoginController;

@Service
public class CaptchaUtil {

	private static final Random random = new Random();
	
	private static final Logger log=LogManager.getLogger(UserLoginController.class);
	
	public BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
		int type = originalImage.getType() == 0 ? BufferedImage.TYPE_INT_RGB : originalImage.getType();
		BufferedImage resizedImage = new BufferedImage(width, height, type);
		Graphics2D g = resizedImage.createGraphics();
		g.drawImage(originalImage, 0, 0, width, height, null);
		g.dispose();
		return resizedImage;
	}

	public String encodeImageToBase64(BufferedImage image) {
		try {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(image, "jpg", baos);
			byte[] bytes = baos.toByteArray();
			return "data:image/jpeg;base64," + java.util.Base64.getEncoder().encodeToString(bytes);
		} catch (IOException e) {
			log.error("Error "+e);
			return "";
		}
	}

	public String generateCaptchaText() {
		int captchaLength = 6;
		StringBuilder captchaText = new StringBuilder();
		for (int i = 0; i < captchaLength; i++) {
			captchaText.append((char) (random.nextInt(26) + 'A'));
			captchaText.append(' ');
		}
		return captchaText.toString().trim();
	}

	public BufferedImage generateCaptchaImage(String captchaText) {
		int width = 240;
		int height = 70;

		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = image.createGraphics();

		g.setColor(java.awt.Color.WHITE);
		g.fillRect(0, 0, width, height);

		Font font = new Font("Arial", Font.PLAIN, 36);
		g.setFont(font);

		g.setColor(java.awt.Color.BLACK);

		g.drawString(captchaText, 10, 40);

		g.dispose();

		return image;
	}
}
