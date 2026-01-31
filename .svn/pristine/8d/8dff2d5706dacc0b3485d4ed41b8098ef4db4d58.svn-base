package com.credentek.fantailp.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Date;
import java.util.Enumeration;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.apache.logging.log4j.*;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.itextpdf.text.pdf.codec.Base64;

import net.oauth.signature.pem.PEMReader;
import net.oauth.signature.pem.PKCS1EncodedKeySpec;

@SuppressWarnings({ "unused" })
public class Crypt {

	static {
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
	}

	protected static Logger log = LogManager.getLogger(Crypt.class);
	String m_cmd;
	private long m_threadID;
	private String m_encryptMethod;
	private String m_privateKeyFileName;
	private String status;
	private String m_msg;
	char[] m_key;
	char[] m_iv;

	public String GeneratePassPhrase(long p_passPhraseLen, long reqID, String path) {
		log.info("Inside GeneratePassPhrase() of Crypt");
		String p_passPhrase = "";
		String randPwFile = "randPwFile";
		String agntID = "0";
		log.info("Start of the p_passPhrase method");
		p_passPhrase = randomPassPhrase();
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(path + reqID + randPwFile));
			writer.write(p_passPhrase);
		} catch (IOException e) {
		} finally {
			try {
				if (writer != null)
					writer.close();
			} catch (IOException e) {
			}
		}

		log.info("End of the p_passPhrase method");

		return p_passPhrase;
	}

	static final String AB = "q>e9&t!U)*PZ25~!";
	static Random rnd = new Random();

	public static String randomPassPhrase() {
		StringBuilder sb = new StringBuilder(16);
		for (int i = 0; i < 16; i++)
			sb.append(AB.charAt(rnd.nextInt(AB.length())));
		return sb.toString();
	}

	public static String randomString() {
		Random rand = new Random();
		StringBuilder sb = new StringBuilder(16);
		while (sb.toString().length() < 16) {
			String str = rand.nextInt(9) + "" + rand.nextInt(9) + "" + rand.nextInt(9);
			sb.append(str);
			sb.append("0");
		}

		return sb.toString();
	}

	public static String aesrandom() {
		Random rand = new Random();
		StringBuilder sb = new StringBuilder(16);
		while (sb.toString().length() < 16) {
			String str = rand.nextInt(9) + "" + rand.nextInt(9) + "" + rand.nextInt(9);
			sb.append(str);
			sb.append("0");
		}

		return sb.toString();
	}

	public String EncryptPassPhrase(String p_passPhrase, String dbPublicKey) {

		try {

			X509EncodedKeySpec spec = new X509EncodedKeySpec(Base64.decode(dbPublicKey));
			KeyFactory kf = KeyFactory.getInstance("RSA");

			PublicKey pubKey = kf.generatePublic(spec);
			Cipher cipher = Cipher.getInstance("RSA");
			cipher.init(Cipher.ENCRYPT_MODE, pubKey);

			byte encString[] = cipher.doFinal(p_passPhrase.getBytes());
			return stringToHex(encString);
		} catch (NoSuchAlgorithmException e) {
			log.error("", e);
			return "ERROR";
		} catch (InvalidKeySpecException e) {
			log.error("", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("", e);
			return "ERROR";
		} catch (IllegalBlockSizeException e) {
			log.error("", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("", e);
			return "ERROR";
		}
	}

	/* convert string to hex */
	public static String stringToHex(byte bytes[]) {

		StringBuilder sb = new StringBuilder(bytes.length * 2);
		Formatter formatter = new Formatter(sb);
		for (byte b : bytes) {
			formatter.format("%08X", b);
		}

		return sb.toString();
	}

	@SuppressWarnings("finally")
	private String ExecuteCryptCommand(String p_cmd, String check, String agntID, long reqID, String path) {
		String processOutput = "";
		Process p;
		log.info("Start of the executeCryptCommand method");
		log.info(
				"p_cmd:: " + p_cmd + "check ::" + check + "agntID ::" + agntID + "reqID ::" + reqID + "path ::" + path);
		try {

			p = Runtime.getRuntime().exec(p_cmd);
			int w = p.waitFor();

			if (check.equals("EncryptPass")) {

				File file = new File(path + reqID + agntID + "encKeyTemp.key");
				FileInputStream fin = null;
				try {
					fin = new FileInputStream(file);
					byte fileContent[] = new byte[(int) file.length()];

					fin.read(fileContent);
					// create string from byte array
					String strFileContent = stringToHex(fileContent);
					processOutput = strFileContent;
				} catch (FileNotFoundException e) {
					log.error("File not found" + e);
					processOutput = "";
					return processOutput;
				} catch (IOException ioe) {
					log.error("Exception while reading the file " + ioe);
					processOutput = "";

				} catch (Exception e) {
					log.error("Exception :" + e);

				} finally {
					fin.close();
					return processOutput;
				}
			} else if (check.equals("decryptText")) {
				log.info("In decrypt::");
				// Check if we can decrypt the message to get original file
				File file = new File(path + agntID + "_decrypt.txt");
				FileInputStream fin = null;
				try {
					fin = new FileInputStream(file);
					byte fileContent[] = new byte[(int) file.length()];

					fin.read(fileContent);
					// create string from byte array
					String strFileContent = new String(fileContent);
					processOutput = strFileContent;

					log.info("process op :" + processOutput);
				} catch (FileNotFoundException e) {
					log.info("File not found" + e);
					processOutput = "";
					return processOutput;
				} catch (IOException ioe) {
					log.info("Exception while reading the file " + ioe);
					processOutput = "";

				} catch (Exception e) {
					log.info("Exception :" + e);

				} finally {
					fin.close();
					return processOutput;
				}

			} else {
				// Read password file
				File file = new File(path + reqID + "randPwFile");
				FileInputStream fin = null;
				try {
					fin = new FileInputStream(file);
					byte fileContent[] = new byte[(int) file.length()];

					fin.read(fileContent);
					// create string from byte array
					String strFileContent = stringToHex(fileContent);
					processOutput = strFileContent;

				} catch (FileNotFoundException e) {
					log.info("File not found" + e);
					processOutput = "";

				} catch (IOException ioe) {
					log.info("Exception while reading the file " + ioe);
					processOutput = "";

				} catch (Exception e) {
					log.info("Exception :" + e);

				} finally {
					fin.close();
					return processOutput;
				}
			}
		} catch (IOException e) {
			log.error("IOException :" + e);
			processOutput = "";
			return processOutput;
		} catch (InterruptedException e) {
			log.error("InterruptedException :" + e);
			processOutput = "";
			return processOutput;
		} catch (Exception e) {
			log.info("Exception :" + e);

		} finally {
			return processOutput;
		}

	}

	public String decryptText(String p_key, String p_data) {

		try {
			p_key = bitCutStr(p_key);
			KeyFactory kf = KeyFactory.getInstance("RSA");
			byte[] encodedPv = Base64.decode(p_key);
			PKCS8EncodedKeySpec keySpecPv = new PKCS8EncodedKeySpec(encodedPv);
			PrivateKey privateKey = kf.generatePrivate(keySpecPv);
			Cipher cipher = Cipher.getInstance("RSA");
			cipher.init(Cipher.DECRYPT_MODE, privateKey);

			byte[] decString = cipher.doFinal(Base64.decode(p_data));
			byte[] finalString = Base64.decode(new String(decString));
			return new String(finalString);
		} catch (NoSuchAlgorithmException e) {
			log.error("", e);
			return "ERROR";
		} catch (InvalidKeySpecException e) {
			log.error("", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("", e);
			return "ERROR";
		} catch (IllegalBlockSizeException e) {
			log.error("", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("", e);
			return "ERROR";
		}
	}

	public static String bitCutStr(String str) {
		int j = 0;
		String encryptedKey = str;
		String encTemp = "";

		String temp = encryptedKey;
		int enclength = encryptedKey.length();

		while (true) {
			j = temp.length();
			if (j > 64) {
				encTemp = encTemp + temp.substring(0, 64) + "\n";
			} else {
				encTemp = encTemp + temp.substring(0, j) + "\n";
			}

			j = temp.length();

			if (j > 64) {
				temp = temp.substring(64);
			}
			if (j <= 64)
				break;
		}
		return encTemp;
	}

	final SecretKeySpec secretKey = new SecretKeySpec(AB.getBytes(), "AES");

	public String EncryptString(String p_inStr, long p_inStrLen, String p_outStr, long p_outStrLen,
			SecretKeySpec p_secreteKey)
			throws NoSuchProviderException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
		log.info("Inside EncryptString() of CryptJava");

		byte[] ivBytes = new byte[16];
		ivBytes[0] = 0;
		ivBytes[1] = 0;
		ivBytes[2] = 0;
		ivBytes[3] = 0;
		ivBytes[4] = 0;
		ivBytes[5] = 0;
		ivBytes[6] = 0;
		ivBytes[7] = 0;
		ivBytes[8] = 0;
		ivBytes[9] = 0;
		ivBytes[10] = 0;
		ivBytes[11] = 0;
		ivBytes[12] = 0;
		ivBytes[13] = 0;
		ivBytes[14] = 0;
		ivBytes[15] = 0;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

		Cipher dcipher = null;
		AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivBytes);

		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			dcipher.init(Cipher.ENCRYPT_MODE, p_secreteKey, ivSpec);
		} catch (NoSuchAlgorithmException e) {

			log.error("NoSuchAlgorithmException :" + e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {

			log.error("NoSuchPaddingException :" + e);
			return "ERROR";
		} catch (InvalidKeyException e) {

			log.error("InvalidKeyException :" + e);
			return "ERROR";
		} catch (Exception e) {

			log.error("Exception :" + e);
			return "ERROR";
		}
		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(p_inStr.getBytes("UTF-8"));
			p_outStr = new String(utf8, "ISO-8859-1");
		} catch (IllegalBlockSizeException e) {

			log.error("IllegalBlockSizeException :" + e);
			return "ERROR";
		} catch (BadPaddingException e) {

			log.error("BadPaddingException :" + e);
			return "ERROR";
		} catch (UnsupportedEncodingException e) {

			log.error("UnsupportedEncodingException :" + e);
			return "ERROR";
		} catch (Exception e) {

			log.error("Exception :" + e);
			return "ERROR";
		}

		StringBuilder l_hexKeyPtr = new StringBuilder();
		int l_result = p_outStr.length();

		char[] array = new char[l_result];
		array = p_outStr.toCharArray();
		String l_padding = "00000000";
		String hex = "";
		String l_paddedHex = "";
		for (int cnt = 0; cnt < l_result; cnt++) {

			hex = Integer.toHexString((int) p_outStr.charAt(cnt) & 0xFFFF); // Pravin - 13-Mar-2017
			l_paddedHex = l_padding.substring(hex.length()) + hex.toUpperCase(); // Pravin - 13-Mar-2017

			l_hexKeyPtr.append(l_paddedHex);

		}

		log.info("End of  EncryptString() of CryptJava");
		return l_hexKeyPtr.toString();
	}

	public String DecryptString(String p_inStr, long p_inStrLen, String p_outStr, long p_outStrLen,
			SecretKeySpec p_secreteKey)
			throws NoSuchProviderException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
		log.info("Inside DecryptString() of CryptJava");
		status = "SUCCESS";

		p_outStr = null;
		p_outStrLen = 0;

		int l_outLen = 0;
		int l_tempLen = 0;
		char[] l_encKey = new char[(int) p_inStrLen + 1];
		long l_encDataLen = 0;
		int l_encKeyLen = 0;
		String l_buf = null;
		char[] l_iv = new char[8];
		String l_errPtr;
		int l_encChar = 0;
		if (p_inStr == null || p_inStr.length() < 8) {
			return " ";
		}

		for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 8) {
			l_buf = p_inStr.substring(cnt, cnt + 8);
			l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion

			l_encKey[l_encKeyLen] = (char) l_encChar;
			l_encKeyLen++;
		}

		byte[] b = new byte[l_encKeyLen];

		for (int i = 0; i < b.length; i++) {
			b[i] = (byte) l_encKey[i];
		}

		byte[] ivBytes = new byte[16];
		ivBytes[0] = 0;
		ivBytes[1] = 0;
		ivBytes[2] = 0;
		ivBytes[3] = 0;
		ivBytes[4] = 0;
		ivBytes[5] = 0;
		ivBytes[6] = 0;
		ivBytes[7] = 0;
		ivBytes[8] = 0;
		ivBytes[9] = 0;
		ivBytes[10] = 0;
		ivBytes[11] = 0;
		ivBytes[12] = 0;
		ivBytes[13] = 0;
		ivBytes[14] = 0;
		ivBytes[15] = 0;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		Cipher dcipher = null;
		AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivBytes);

		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			dcipher.init(Cipher.DECRYPT_MODE, p_secreteKey, ivSpec);
		} catch (NoSuchAlgorithmException e) {

			log.error("", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {

			log.error("NoSuchPaddingException :" + e);
			return "ERROR";
		} catch (InvalidKeyException e) {

			log.error("InvalidKeyException " + e);
			return "ERROR";
		} catch (Exception e) {

			log.error("Exception :" + e);
			return "ERROR";
		}

		int ctLength = b.length;
		byte[] plainText = new byte[dcipher.getOutputSize(ctLength)];
		;

		int ptLength = 0;

		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(b);
			p_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {

			log.error("IllegalBlockSizeException " + e);
			return "ERROR";
		} catch (BadPaddingException e) {

			log.error(" BadPaddingException: " + e);
			return "ERROR";
		} catch (Exception e) {

			log.error("Exception :" + e);
			return "ERROR";
		}

		log.info("End of  DecryptString() of CryptJava");
		return p_outStr;

	}

	public static byte[] hexStringToByteArray(String s) {
		int len = s.length();
		byte[] data = new byte[len / 8];
		for (int i = 0; i < len; i += 8) {
			data[i / 8] = (byte) ((Character.digit(s.charAt(i + 6), 16) << 4) + Character.digit(s.charAt(i + 7), 16));
		}
		return data;
	}

	public static String EncryptString(String p_inStr, String p_randomKey) {
		log.info("Inside encrypString for token in CryptJava");
		final SecretKeySpec secretKey = new SecretKeySpec(p_randomKey.getBytes(), "AES");

		byte[] ivBytes = new byte[16];
		ivBytes[0] = 0;
		ivBytes[1] = 0;
		ivBytes[2] = 0;
		ivBytes[3] = 0;
		ivBytes[4] = 0;
		ivBytes[5] = 0;
		ivBytes[6] = 0;
		ivBytes[7] = 0;
		ivBytes[8] = 0;
		ivBytes[9] = 0;
		ivBytes[10] = 0;
		ivBytes[11] = 0;
		ivBytes[12] = 0;
		ivBytes[13] = 0;
		ivBytes[14] = 0;
		ivBytes[15] = 0;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		String p_outStr = "";
		Cipher dcipher = null;
		AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivBytes);

		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			dcipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);
		} catch (NoSuchAlgorithmException e) {

			log.error("NoSuchAlgorithmException :" + e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {

			log.error("NoSuchAlgorithmException :" + e);
			return "ERROR";
		} catch (InvalidKeyException e) {

			log.error("InvalidKeyException :" + e);
			return "ERROR";
		} catch (InvalidAlgorithmParameterException e) {

			log.error("InvalidAlgorithmParameterException :" + e);
			return "ERROR";
		} catch (Exception e) {

			log.error("Exception :" + e);
			return "ERROR";
		}
		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(p_inStr.getBytes("UTF-8"));
			p_outStr = new String(utf8, "ISO-8859-1");
		} catch (IllegalBlockSizeException e) {

			log.error(" IllegalBlockSizeException:", e);
			return "ERROR";
		} catch (BadPaddingException e) {

			log.error("BadPaddingException :", e);
			return "ERROR";
		} catch (UnsupportedEncodingException e) {
			log.error("UnsupportedEncodingException :", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("Exception :", e);
			return "ERROR";
		}

		String encodedStr = Base64.encodeBytes(utf8);
		log.info("End of  encrypString for token in CryptJava");
		return encodedStr;

	}

	public static String DecryptString(String p_inStr, String p_randomKey) {

		log.info("Inside DecryptString for token in CryptJava");
		final SecretKeySpec secretKey = new SecretKeySpec(p_randomKey.getBytes(), "AES");
		String p_outStr = "";
		int p_outStrLen;
		;
		p_outStr = null;
		p_outStrLen = 0;

		int l_outLen = 0;
		int l_tempLen = 0;
		char[] l_encKey = new char[20000 + 1];
		long l_encDataLen = 0;
		int l_encKeyLen = 0;
		String l_buf = null;
		char[] l_iv = new char[8];
		String l_errPtr;
		int l_encChar = 0;
		int p_inStrLen = p_inStr.length();

		if (p_inStr == null || p_inStr.length() < 8) {
			return " ";
		}
		byte[] b = Base64.decode(p_inStr);

		byte[] ivBytes = new byte[16];
		ivBytes[0] = 0;
		ivBytes[1] = 0;
		ivBytes[2] = 0;
		ivBytes[3] = 0;
		ivBytes[4] = 0;
		ivBytes[5] = 0;
		ivBytes[6] = 0;
		ivBytes[7] = 0;
		ivBytes[8] = 0;
		ivBytes[9] = 0;
		ivBytes[10] = 0;
		ivBytes[11] = 0;
		ivBytes[12] = 0;
		ivBytes[13] = 0;
		ivBytes[14] = 0;
		ivBytes[15] = 0;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

		Cipher dcipher = null;
		AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivBytes);

		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			dcipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);
		} catch (NoSuchAlgorithmException e) {

			log.error("NoSuchAlgorithmException :" + e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {

			log.error("NoSuchPaddingException :" + e);
			return "ERROR";
		} catch (InvalidKeyException e) {

			log.error("InvalidKeyException :" + e);
			return "ERROR";
		} catch (InvalidAlgorithmParameterException e) {
			log.error("InvalidAlgorithmParameterException :" + e);
			return "ERROR";
		} catch (Exception e) {
			log.error("Exception :" + e);
			return "ERROR";
		}

		int ctLength = b.length;
		byte[] plainText = new byte[dcipher.getOutputSize(ctLength)];
		;

		int ptLength = 0;

		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(b);
			p_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {

			log.error("IllegalBlockSizeException :" + e);
			return "ERROR";
		} catch (BadPaddingException e) {

			log.error("BadPaddingException :" + e);
			return "ERROR";
		} catch (Exception e) {
			log.error("Exception :" + e);
			return "ERROR";
		}
		log.info("End of  DecryptString for token in CryptJava");
		return p_outStr;
	}

	String DecryptDataUsingPrivateKey(String p_encInData, long p_encInDataLen, String p_drcData,
			PrivateKey p_privateKey) {
		log.info("Inside DecryptDataUsingPrivateKey ");

		char[] l_encData = new char[4096 + 1];
		char[] l_drcData = new char[4096 + 1];
		char[] l_encKey = new char[4096 + 1];
		String l_buf = null;
		String l_errPtr;
		int l_encChar = 0;
		int l_result = 0;
		long l_encDataLen = 0;
		int l_encKeyLen = 0;

		for (int cnt = 0; cnt < p_encInDataLen; cnt = cnt + 8) {
			l_buf = p_encInData.substring(cnt, cnt + 8);
			l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion

			l_encKey[l_encKeyLen] = (char) l_encChar;
			l_encKeyLen++;
		}

		byte[] b = new byte[l_encKeyLen];

		for (int i = 0; i < b.length; i++) {
			b[i] = (byte) l_encKey[i];
		}

		byte[] plainText = null;
		Cipher cipher = null;
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		try {
			cipher = Cipher.getInstance("RSA/None/PKCS1Padding", "BC");

		} catch (NoSuchAlgorithmException e2) {
			log.error("NoSuchAlgorithmException :" + e2);
			return "ERROR";
		} catch (NoSuchProviderException e2) {

			log.error("NoSuchProviderException :" + e2);
			return "ERROR";
		} catch (NoSuchPaddingException e2) {

			log.error("NoSuchPaddingException :" + e2);
			return "ERROR";
		} catch (Exception e) {
			log.error("Exception :" + e);
			return "ERROR";
		}

		try {
			cipher.init(Cipher.DECRYPT_MODE, p_privateKey);

			plainText = cipher.doFinal(b);

		} catch (InvalidKeyException e1) {

			log.error("InvalidKeyException :" + e1);
			return "ERROR";
		} catch (IllegalBlockSizeException e) {

			log.error("IllegalBlockSizeException :" + e);
			return "ERROR";
		} catch (BadPaddingException e) {

			log.error("BadPaddingException :" + e);
			return "ERROR";
		} catch (Exception e) {

			log.error("Exception :" + e);
			return "ERROR";
		}
		log.info("End of DecryptDataUsingPrivateKey ");
		return new String(plainText);
	}

	private static PublicKey getPublicKeyFromPem(String pem) throws GeneralSecurityException, IOException {
		InputStream stream = new ByteArrayInputStream(pem.getBytes("UTF-8"));

		PEMReader reader = new PEMReader(stream);
		byte[] bytes = reader.getDerBytes();
		PublicKey pubKey;

		if (PEMReader.PUBLIC_X509_MARKER.equals(reader.getBeginMarker())) {
			KeySpec keySpec = new X509EncodedKeySpec(bytes);
			KeyFactory fac = KeyFactory.getInstance("RSA");
			pubKey = fac.generatePublic(keySpec);
		} else if (PEMReader.CERTIFICATE_X509_MARKER.equals(reader.getBeginMarker())) {
			pubKey = getPublicKeyFromDerCert(bytes);
		} else {
			throw new IOException(
					"Invalid PEM fileL: Unknown marker for " + " public key or cert " + reader.getBeginMarker());
		}

		return pubKey;
	}

	private static PublicKey getPublicKeyFromDerCert(byte[] certObject) throws GeneralSecurityException {
		CertificateFactory fac = CertificateFactory.getInstance("X509");
		ByteArrayInputStream in = new ByteArrayInputStream(certObject);
		X509Certificate cert = (X509Certificate) fac.generateCertificate(in);
		return cert.getPublicKey();
	}

	public PrivateKey getPrivateKeyFromPem(String pem) throws GeneralSecurityException, IOException {

		InputStream stream = new ByteArrayInputStream(pem.getBytes("UTF-8"));

		PEMReader reader = new PEMReader(stream);
		byte[] bytes = reader.getDerBytes();
		KeySpec keySpec;

		if (PEMReader.PRIVATE_PKCS1_MARKER.equals(reader.getBeginMarker())) {
			keySpec = (new PKCS1EncodedKeySpec(bytes)).getKeySpec();
		} else if (PEMReader.PRIVATE_PKCS8_MARKER.equals(reader.getBeginMarker())) {
			keySpec = new PKCS8EncodedKeySpec(bytes);
		} else {
			throw new IOException("Invalid PEM file: Unknown marker " + "for private key " + reader.getBeginMarker());
		}

		KeyFactory fac = KeyFactory.getInstance("RSA");
		return fac.generatePrivate(keySpec);
	}

	public String getSocketDataByString(String p_recvData, long len, BufferedReader socketInput) {

		log.info("inside getSocketDataByString method");
		char[] dataLenBuf = new char[9 + 1];
		long dataLen1 = 0;
		int bytesToRead = 0;
		long totalBytesRead = 0;
		int bytesRead = 0;
		char[] recvData = new char[50000 + 1];
		recvData[0] = '\0';
		String dataLenStr = "";
		boolean errorInReading = false;
		boolean firstRead = false;
		String messageFromServer = "";
		Socket m_sock = new Socket();
		dataLen1 = len;
		int remBytes = 0;
		try {

			m_sock.setSoTimeout(60 * 10 * 1000);
		} catch (SocketException e1) {
			log.error("TID[" + m_threadID + "]", e1);
		} catch (Exception e) {

			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e1) {
			log.error("TID[" + m_threadID + "] Throwable", e1);
		}

		while (totalBytesRead < dataLen1) {
			recvData[0] = '\0';
			bytesRead = 0;
			remBytes = (int) (dataLen1 - totalBytesRead);

			try {
				if ((remBytes) > 50000) {
					bytesRead = socketInput.read(recvData, 0, 50000);
				} else {
					bytesRead = socketInput.read(recvData, 0, remBytes);

				}
			} catch (IOException e) {
				log.error("TID[" + m_threadID + "]", e);
				messageFromServer = "<SOCKET TIMEOUT>";
				break;
			}
			if (bytesRead == -1) {
				errorInReading = true;
				break;
			} else if (bytesRead > 0) {
				recvData[bytesRead] = '\0';
				totalBytesRead += bytesRead;
				String a = String.valueOf(recvData, 0, bytesRead);
				messageFromServer += a;
				firstRead = true;
			}
			if ((errorInReading == true) && (firstRead == false)) {

				messageFromServer = "ERROR";
			}
		}

		log.info("End of getSocketDataByString");
		return messageFromServer;
	}

	public static String sha1EncryptPass(String input) {
		log.info("Inside sha1EncryptPass of crypt JAVA");
		StringBuffer sb = new StringBuffer();
		MessageDigest mDigest;

		try {
			mDigest = MessageDigest.getInstance("SHA1");
			byte[] result = mDigest.digest(input.getBytes());

			for (int i = 0; i < result.length; i++) {
				sb.append(Integer.toString((result[i] & 0xff) + 0x100, 16).substring(1));
			}

		} catch (NoSuchAlgorithmException e) {
			log.error("NoSuchAlgorithmException :" + e);
		} catch (Exception e) {
			log.error("Exception :" + e);
		}

		log.info("End of sha1EncryptPass of crypt JAVA");
		return sb.toString();
	}

	// Added by Tushar on Date 11-May-2017

	public static String EncryptString_New(String p_inStr, long p_inStrLen) {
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
			log.error("Exception", e1);
		} catch (NoSuchAlgorithmException e) {
			log.error("Exception", e);
		} catch (NoSuchPaddingException e) {
			log.error("Exception", e);
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		try {
			try {

				l_aesCipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("Exception", e);
			}
		} catch (InvalidKeyException e) {
			log.error("Exception", e);
			return "ERROR";
		}
		byte[] utf8;
		String l_outStr = "";
		try {
			utf8 = l_aesCipher.doFinal(p_inStr.getBytes());
			l_outStr = new String(utf8, "ISO-8859-1");
		} catch (IllegalBlockSizeException e) {
			log.error("Exception", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("Exception", e);
			return "ERROR";
		} catch (UnsupportedEncodingException e) {
			log.error("Exception", e);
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

	public static String decryptString_New(String p_inStr, long p_inStrLen) {
		byte[] l_encKey = new byte[p_inStr.length()];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;

		if (p_inStr == null || p_inStr.length() < 2) {
			return "ERROR";
		}
		try {
			for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
				l_buf = p_inStr.substring(cnt, cnt + 2);
				l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
				l_encKey[l_encKeyLen] = (byte) l_encChar;
				l_encKeyLen++;
			}
		} catch (Exception e) {
			return "ERROR";
		}

		byte[] ivBytes = new byte[16];

		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		String l_secreteKey = "QAZXSWEDC17895er";

		// Key Generation
		byte[] keyBytes = null;
		try {
			keyBytes = l_secreteKey.getBytes("UTF-8");
		} catch (UnsupportedEncodingException e2) {
			log.error("Exp: ", e2);
			return "ERROR";
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		Cipher l_aesCipher = null;
		try {
			l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (NoSuchAlgorithmException e1) {
			log.error("Exp: ", e1);
			return "ERROR";
		} catch (NoSuchPaddingException e1) {
			log.error("Exp: ", e1);
			return "ERROR";
		}
		try {
			l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
		} catch (InvalidAlgorithmParameterException e) {
			log.error("Exp: ", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("Exp: ", e);
			return "ERROR";
		}
		String l_outStr = "";
		byte[] utf8;
		try {
			utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
			l_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {
			log.error("Exp: ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("Exp: ", e);
			return "ERROR";
		}
		return l_outStr;
	}

	// Added by Tushar on Date 11-May-2017

	public String EncryptWithToken(String p_inStr, long p_inStrLen) {
		Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		byte[] ivBytes = new byte[16]; // Initialization not required

		Cipher l_aesCipher = null;
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		String l_secKey = "QAZXSWEDC17895er";
		// Key Generation
		byte[] keyBytes = null;
		try {
			keyBytes = l_secKey.getBytes("UTF-8");
			l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (UnsupportedEncodingException e1) {
			log.error("Exception", e1);
		} catch (NoSuchAlgorithmException e) {
			log.error("Exception", e);
		} catch (NoSuchPaddingException e) {
			log.error("Exception", e);
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		try {
			try {

				l_aesCipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
			} catch (InvalidAlgorithmParameterException e) {
				log.error("Exception", e);
			}
		} catch (InvalidKeyException e) {
			log.error("Exception", e);
			return "ERROR";
		}
		byte[] utf8;
		String l_outStr = "";
		try {
			utf8 = l_aesCipher.doFinal(p_inStr.getBytes());
			l_outStr = new String(utf8, "ISO-8859-1");
		} catch (IllegalBlockSizeException e) {
			log.error("Exception", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("Exception", e);
			return "ERROR";
		} catch (UnsupportedEncodingException e) {
			log.error("Exception", e);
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

	public String DecryptWithToken(String p_inStr, long p_inStrLen) {
		byte[] l_encKey = new byte[20000 + 1];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;

		if (p_inStr == null || p_inStr.length() < 2) {
			return " ";
		}

		for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
			l_buf = p_inStr.substring(cnt, cnt + 2);
			l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion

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
			log.error("Exception", e2);
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		Cipher l_aesCipher = null;
		try {
			l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (NoSuchAlgorithmException e1) {
			log.error("Exception", e1);
		} catch (NoSuchPaddingException e1) {
			log.error("Exception", e1);
		}
		try {
			l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
		} catch (InvalidAlgorithmParameterException e) {
			log.error("Exception", e);
		} catch (InvalidKeyException e) {
			log.error("Exception", e);
			return "ERROR";
		}
		String l_outStr = "";
		byte[] utf8;
		try {
			utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
			l_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {
			log.error("Exception", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("Exception", e);
			return "ERROR";
		}
		return l_outStr;
	}

	public String getPublicPrivKeys() {
		StringBuffer sb = null;
		try {
			sb = new StringBuffer();
			KeyPairGenerator kpg = null;
			kpg = KeyPairGenerator.getInstance("RSA");
			kpg.initialize(1024);
			KeyPair kp = kpg.generateKeyPair();
			PrivateKey prk = kp.getPrivate();
			PublicKey puk = kp.getPublic();

			java.util.Base64.Encoder enc = java.util.Base64.getEncoder();
			String pubKey = enc.encodeToString(puk.getEncoded());
			StringBuffer l_keyStr = new StringBuffer();
			l_keyStr.append("-----BEGIN PUBLIC KEY-----");
			l_keyStr.append("\r\n");
			int l_len = pubKey.length();

			for (int cnt = 0; cnt < l_len; cnt = cnt + 64) {
				if ((l_len - cnt) > 64) {
					l_keyStr.append(pubKey.substring(cnt, cnt + 64) + "\r\n");
				} else {
					l_keyStr.append(pubKey.substring(cnt) + "\r\n");
				}
			}
			l_keyStr.append("-----END PUBLIC KEY-----");
			pubKey = l_keyStr.toString();

			l_keyStr = null;
			l_keyStr = new StringBuffer();
			l_keyStr.append("-----BEGIN PRIVATE KEY-----");
			l_keyStr.append("\r\n");
			l_keyStr.append(java.util.Base64.getMimeEncoder().encodeToString(kp.getPrivate().getEncoded()));
			l_keyStr.append("\r\n");
			l_keyStr.append("-----END PRIVATE KEY-----");

			String privKey = l_keyStr.toString();

			sb.append(privKey + "::" + pubKey);
		} catch (Exception e) {
			log.error("", e);
		}

		return sb.toString();
	}

	public static String decryptLicensedKey(String p_inStr, long p_inStrLen) {
		byte[] l_encKey = new byte[20000 + 1];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;

		if (p_inStr == null || p_inStr.length() < 2) {
			return "ERROR";
		}
		try {
			for (int cnt = 0; cnt < p_inStrLen; cnt = cnt + 2) {
				l_buf = p_inStr.substring(cnt, cnt + 2);
				l_encChar = (int) Long.parseLong(l_buf, 16); // Base16 conversion
				l_encKey[l_encKeyLen] = (byte) l_encChar;
				l_encKeyLen++;
			}
		} catch (Exception e) {
			return "ERROR";
		}

		byte[] ivBytes = new byte[16];

		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		String l_secreteKey = "QAZXSWEDC17895er";

		// Key Generation
		byte[] keyBytes = null;
		try {
			keyBytes = l_secreteKey.getBytes("UTF-8");
		} catch (UnsupportedEncodingException e2) {
			log.error("Exp: ", e2);
			return "ERROR";
		}
		SecretKey key = new SecretKeySpec(keyBytes, "AES");
		;
		Cipher l_aesCipher = null;
		try {
			l_aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (NoSuchAlgorithmException e1) {
			log.error("Exp: ", e1);
			return "ERROR";
		} catch (NoSuchPaddingException e1) {
			log.error("Exp: ", e1);
			return "ERROR";
		}
		try {
			l_aesCipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
		} catch (InvalidAlgorithmParameterException e) {
			log.error("Exp: ", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("Exp: ", e);
			return "ERROR";
		}
		String l_outStr = "";
		byte[] utf8;
		try {
			utf8 = l_aesCipher.doFinal(l_encKey, 0, l_encKeyLen);
			l_outStr = new String(utf8);
		} catch (IllegalBlockSizeException e) {
			log.error("Exp: ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("Exp: ", e);
			return "ERROR";
		}
		return l_outStr;
	}

	public static X509Certificate ReadCERT(String key_passwd, String getKeys) {
		FileInputStream is = null;
		Date d1 = null;
		Date d2 = null;
		String alias = "fantailpkey";
		X509Certificate c = null;

		try {
			is = new FileInputStream(getKeys);
		} catch (FileNotFoundException e2) {
			log.error("Exception" + e2);
		}

		KeyStore keystore = null;
		try {
			keystore = KeyStore.getInstance(KeyStore.getDefaultType());
		} catch (KeyStoreException e2) {
			log.error("Exception" + e2);
		}
		try {

			keystore.load(is, key_passwd.toCharArray());

			Enumeration<String> e = null;
			try {
				e = keystore.aliases();
			} catch (KeyStoreException e2) {
				log.error("Exception", e2);
			}
			while (e.hasMoreElements()) {
				alias = e.nextElement();
				// X509Certificate c = null;
				try {
					c = (X509Certificate) keystore.getCertificate(alias);
				} catch (KeyStoreException e1) {
					log.error("Exception", e1);
				}

				d1 = c.getNotBefore();
				d2 = c.getNotAfter();
			}

		} catch (NoSuchAlgorithmException e1) {

			log.error("Exception" + e1);
		} catch (CertificateException e1) {
			log.error("Exception" + e1);
		} catch (IOException e1) {
			e1.printStackTrace();
		}

		return c;

	}

	public String HttpServiceFunction(String p_reqAPIString, String p_urlAPIString) {
		StringBuffer l_resHttpServer = new StringBuffer();
		String l_respApiData = "";
		try {

			URL l_urlString = new URL(p_urlAPIString);
			HttpURLConnection l_httpURLcon = (HttpURLConnection) l_urlString.openConnection();
			l_httpURLcon.setDoOutput(true);
			l_httpURLcon.setRequestMethod("POST");
			l_httpURLcon.setConnectTimeout(3 * 60 * 1000);
			l_httpURLcon.setReadTimeout(3 * 60 * 1000);
			DataOutputStream l_writeHttpReq = new DataOutputStream(l_httpURLcon.getOutputStream());
			l_writeHttpReq.write(p_reqAPIString.getBytes());
			l_writeHttpReq.flush();
			l_writeHttpReq.close();
			if (l_httpURLcon.getResponseCode() == HttpURLConnection.HTTP_OK) {
				BufferedReader l_respAPIBufReader = new BufferedReader(
						new InputStreamReader(l_httpURLcon.getInputStream()));

				while ((l_respApiData = l_respAPIBufReader.readLine()) != null) {
					l_resHttpServer.append(l_respApiData);
				}

				l_respApiData = l_resHttpServer.toString();
				l_respAPIBufReader.close();
			} else {
				int exceptionCD = l_httpURLcon.getResponseCode();
				log.info("Unable to Connect server " + exceptionCD);
			}

		} catch (IOException e) {
			log.error("", e);
			l_respApiData = "ERROR";
		} catch (Exception e) {
			log.error("", e);
			l_respApiData = "ERROR";
		} catch (Throwable e) {
			log.error("", e);
			l_respApiData = "ERROR";
		}
		return l_respApiData;
	}

}
