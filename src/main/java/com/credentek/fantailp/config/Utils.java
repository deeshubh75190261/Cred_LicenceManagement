package com.credentek.fantailp.config;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.Date;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Utils {

	private static final Logger log = LogManager.getLogger(Utils.class);

	public static String generateLicenseKey(String l_bankID, String l_startDate, String l_endDate,
			String l_componentType, String l_hostName, int l_agntCount) {
		Utils cu = new Utils();
		String l_activationkey = String.format("%s|%s|%s|%s|%s|%d", l_bankID, l_startDate, l_endDate, l_componentType,
				l_hostName, l_agntCount);
//		log.info("l_activationkey " + l_activationkey);
		String en = null;
		en = cu.EncryptString(l_activationkey, l_activationkey.length());
//		log.info("Your Encrypted License Key: {}", en);

		String de = cu.decryptLicensedKey(en, en.length());
//		log.info("Your Decrypted License Key: {}", de);

		return en;

	}

	public String EncryptString(String p_inStr, long p_inStrLen) {
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		byte[] ivBytes = new byte[16];

		Cipher l_aesCipher = null;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		String l_secKey = "QAZXSWEDC17895er";
		// Key Generation
		byte[] keyBytes = null;
		try {
			keyBytes = l_secKey.getBytes("UTF-8");
			l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (UnsupportedEncodingException e1) {
			log.error("UnsupportedEncodingException ", e1);
		} catch (NoSuchAlgorithmException e) {
			log.error("NoSuchAlgorithmException ", e);
		} catch (NoSuchPaddingException e) {
			log.error("NoSuchPaddingException", e);
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		try {
			try {

				l_aesCipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("InvalidAlgorithmParameterException", e);
			}
		} catch (InvalidKeyException e) {
			log.error("InvalidKeyException", e);
			return "ERROR";
		}
		byte[] utf8;
		String l_outStr = "";
		try {
			utf8 = l_aesCipher.doFinal(p_inStr.getBytes());
			l_outStr = new String(utf8, "ISO-8859-1");
		} catch (IllegalBlockSizeException e) {
			log.error("IllegalBlockSizeException", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("BadPaddingException", e);
			return "ERROR";
		} catch (UnsupportedEncodingException e) {
			log.error("UnsupportedEncodingException", e);
			return "ERROR";
		}

		StringBuilder l_hexKeyPtr = new StringBuilder();
		int l_result = l_outStr.length();
		String l_padding = "00";
		String hex = "";
		String l_paddedHex = "";
		for (int cnt = 0; cnt < l_result; cnt++) {

			hex = Integer.toHexString((int) l_outStr.charAt(cnt) & 0xFFFF); // Pravin - 13-Mar-2017
			l_paddedHex = l_padding.substring(hex.length()) + hex.toUpperCase(); // Pravin - 13-Mar-2017
			l_hexKeyPtr.append(l_paddedHex);
		}

		return l_hexKeyPtr.toString();
	}

	public static String decryptLicensedKey(String p_inStr, long p_inStrLen) {
		byte[] l_encKey = new byte[20000 + 1];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;

		if (p_inStr == null || p_inStr.length() < 2) {
			return " ";
		}

		for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
			l_buf = p_inStr.substring(cnt, cnt + 2);
			l_encChar = (int) Long.parseLong(l_buf, 16);

			l_encKey[l_encKeyLen] = (byte) l_encChar;
			l_encKeyLen++;
		}
		byte[] ivBytes = new byte[16];

		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		String l_secreteKey = "QAZXSWEDC17895er";

		// Key Generation
		byte[] keyBytes = null;
		try {
			keyBytes = l_secreteKey.getBytes("UTF-8");
		} catch (UnsupportedEncodingException e2) {
			log.error("UnsupportedEncodingException", e2);
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		Cipher l_aesCipher = null;
		try {
			l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (NoSuchAlgorithmException e1) {
			log.error("NoSuchAlgorithmException", e1);
		} catch (NoSuchPaddingException e1) {
			log.error("NoSuchPaddingException", e1);
		}
		try {
			l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
		} catch (InvalidAlgorithmParameterException e) {
			log.error("InvalidAlgorithmParameterException", e);
		} catch (InvalidKeyException e) {
			log.error("InvalidKeyException", e);
			return "ERROR";
		}
		String l_outStr = "";
		byte[] utf8;
		try {
			utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
			l_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {
			log.error("IllegalBlockSizeException", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("BadPaddingException", e);
			return "ERROR";
		}
		return l_outStr;
	}

	public static String safeString(Object obj) {

		if (obj != null) {
			return String.valueOf(obj);
		} else {
			return "";
		}

	}

	public static long safeLong(Object obj) {

		if (obj != null) {
			return Long.parseLong(String.valueOf(obj));
		} else {
			return 0;
		}

	}

	public static String convertDateFormat(Date origDate, String targetFormat) {
		String targetDate = null;
		try {
			DateFormat formatter = new SimpleDateFormat(targetFormat);
			targetDate = formatter.format(origDate);
		} catch (Exception pe) {
			log.error("Error", pe);
		}
		return targetDate;
	}

	public static Date toDate(String strDate, String format) {
		Date date = null;

		try {
			if (strDate.equals(""))
				return date;

			DateFormat formatter = new SimpleDateFormat(format);
			date = (Date) formatter.parse(strDate);
		} catch (ParseException pe) {
			log.error("Error", pe);
		}
		return date;
	}

	public static String getComponentName(String componentCode) {
		String l_componentName = "";
		try {

			switch (componentCode) {
			case "MGR":
				l_componentName = "Manager";
				break;
			case "3CD":
				l_componentName = "3C Dashboard";
				break;
			case "AGW":
				l_componentName = "Agent for Window";
				break;
			case "AGU":
				l_componentName = "Agent for UNIX";
				break;
			case "AGJ":
				l_componentName = "Agent for Java";
				break;
			case "PTR":
				l_componentName = "Passthrough";
				break;
			case "SFT":
				l_componentName = "Secure Gate Way";
				break;
			case "WBP":
				l_componentName = "WebPortal";
				break;
			case "USR":
				l_componentName = "Controller";
				break;
			case "TFE":
				l_componentName = "Transformation Engine";
				break;
			default:
				l_componentName = "AGU";
				log.info("INVALID OPTION");
				break;
			}

		} catch (Exception e) {
			log.error("Error in getComponentName: ", e);
		}
		return l_componentName;
	}

	public static String encrypt(String pKey, String text) {
		String stext = rightPad(text, 16, (char) 0);
		String skey = rightPad(pKey, 16, (char) 0);
		String encryptedText = "";
		String temp = "";
		String temp1 = "";

		int i = 0, j = 0, t = 0, a = 0, b = 0;

		for (; j < 16; j++) {
			i = asciiVal(stext.substring(j, j + 1)) + asciiVal(skey.substring(j, j + 1));

			i = i % 126;
			temp = temp + (char) i;

		}

		for (i = 0; i < 16; i++) {
			t = asciiVal(temp.substring(i, i + 1));
			a = t % 16;
			b = (t - a) / 16;

			if (b < 10) {
				temp1 = String.valueOf((char) (b + 48));
			} else {
				temp1 = String.valueOf((char) (b - 10 + 65));

			}
			;
			if (a < 10) {
				temp1 = temp1 + (char) (a + 48);

			} else {
				temp1 = temp1 + (char) (a - 10 + 65);
			}

			encryptedText = encryptedText + temp1;
		}

		return encryptedText;
	}

	public static String decrypt(String pKey, String encryptedText) {
		String skey = rightPad(pKey, 16, (char) 0);
		String decryptedText = "";
		String temp = "";
		int i, j, t, a, b;

		for (i = 0; i < encryptedText.length(); i += 2) {
			String pair = encryptedText.substring(i, i + 2);
			t = asciiVal(pair.charAt(0)) * 16 + asciiVal(pair.charAt(1));

			a = t % 16;
			b = (t - a) / 16;
			temp += (char) (a + 48);
			temp += (char) (b + 48);
		}

		for (j = 0; j < 16; j++) {
			i = asciiVal(temp.substring(j * 2, j * 2 + 1)) - asciiVal(skey.substring(j, j + 1));

			if (i < 0) {
				i += 126;
			}
			decryptedText += (char) i;
		}

		return decryptedText;
	}

	public static int asciiVal(char ch) {
		return (int) ch;
	}

	private static int asciiVal(String str) {
		int s = 0;
		for (int i = 0; i < str.length(); ++i) {
			char c = str.charAt(i);
			s = (int) c;

		}
		return s;
	}

	private static String rightPad(String str, int size, char padChar) {
		if (str == null) {
			return null;
		}
		int pads = size - str.length();
		if (pads <= 0) {
			return str;
		}
		if (pads > size) {
			return rightPad(str, size, padChar);
		}
		return str.concat(padding(pads, padChar));
	}

	// repetation of padchar
	private static String padding(int repeat, char padChar) throws IndexOutOfBoundsException {
		if (repeat < 0) {
			throw new IndexOutOfBoundsException("Cannot pad a negative amount: " + repeat);
		}
		final char[] buf = new char[repeat];
		for (int i = 0; i < buf.length; i++) {
			buf[i] = padChar;
		}
		return new String(buf);
	}

	public static String getNameOfMonth(String value) {
		String month = "";
		switch (value) {
		case "1":
			month = "Jan";
			break;
		case "2":
			month = "Feb";
			break;
		case "3":
			month = "Mar";
			break;
		case "4":
			month = "Apr";
			break;
		case "5":
			month = "May";
			break;
		case "6":
			month = "Jun";
			break;
		case "7":
			month = "Jul";
			break;
		case "8":
			month = "Aug";
			break;
		case "9":
			month = "Sep";
			break;
		case "10":
			month = "Oct";
			break;
		case "11":
			month = "Nov";
			break;
		case "12":
			month = "Dec";
			break;
		default:
			month = "Invalid";
		}
		return month;
	}

	public static String toDateddMMMYYYY(String dateString) {
		SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
		SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy");

		try {
			Date date = inputFormat.parse(dateString);
			return outputFormat.format(date);
		} catch (ParseException e) {
			log.error("Exception :" + e);
			return null;
		}
	}

	public static String toDateMonthToYear(String dateString) {
		SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
		SimpleDateFormat outputFormat = new SimpleDateFormat("MMM yyyy");

		try {
			Date date = inputFormat.parse(dateString);
			return outputFormat.format(date);
		} catch (ParseException e) {
			log.error("Exception :" + e);
			return null;
		}
	}

	public static Map<String, Integer> sortMapByMonthDescending(Map<String, Integer> map) {

		Map<String, Integer> sortedMap = new TreeMap<>(new Comparator<String>() {
			@Override
			public int compare(String month1, String month2) {
				String[] parts1 = month1.split(" ");
				String[] parts2 = month2.split(" ");

				int yearComparison = parts2[1].compareTo(parts1[1]);
				if (yearComparison == 0) {
					int month1Index = Arrays.asList(new DateFormatSymbols().getShortMonths()).indexOf(parts1[0]);
					int month2Index = Arrays.asList(new DateFormatSymbols().getShortMonths()).indexOf(parts2[0]);
					return Integer.compare(month2Index, month1Index);
				}
				return yearComparison;
			}
		});

		sortedMap.putAll(map);
		return sortedMap;
	}

	private static final String ALGORITHM = "AES";
	private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";
	private static final String secretKey = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890";

	public static String aes256Encrypt(String decryptedText) throws Exception {
		try {
			// Generate a valid 256-bit AES key
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			digest.update(secretKey.substring(0, 31).getBytes("UTF-8"));
			byte[] keyBytes = new byte[32]; // 256 bits
			System.arraycopy(digest.digest(), 0, keyBytes, 0, keyBytes.length);

			SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, ALGORITHM);
			Cipher cipher = Cipher.getInstance(TRANSFORMATION);
			cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);
			byte[] encryptedBytes = cipher.doFinal(decryptedText.getBytes("UTF-8"));
			return Base64.getEncoder().encodeToString(encryptedBytes);
		} catch (Exception e) {
			log.error("Error while aes256Encrypt:", e);
			return "";
		}
	}

	public static String aes256Decrypt(String encryptedText) throws Exception {
		try {
			// Generate a valid 256-bit AES key
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			digest.update(secretKey.substring(0, 31).getBytes("UTF-8"));
			byte[] keyBytes = new byte[32]; // 256 bits
			System.arraycopy(digest.digest(), 0, keyBytes, 0, keyBytes.length);

			SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, ALGORITHM);
			Cipher cipher = Cipher.getInstance(TRANSFORMATION);
			cipher.init(Cipher.DECRYPT_MODE, secretKeySpec);
			byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
			return new String(decryptedBytes, "UTF-8");
		} catch (Exception e) {
			log.error("Error while aes256Decrypt:", e);
			return "";
		}
	}

}
