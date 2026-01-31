package com.credentek.fantailp.util;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

import javax.crypto.Cipher;

public class Decrypt {
	private static final String ALGORITHM = "RSA";

	public static PrivateKey privateKeyFromString(String privateKeyStr) throws Exception {
		byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyStr);
		PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
		KeyFactory keyFactory = KeyFactory.getInstance(ALGORITHM);
		return keyFactory.generatePrivate(keySpec);
	}

	public static byte[] decrypt(byte[] encryptedData, PrivateKey privateKey) throws Exception {
		Cipher cipher = Cipher.getInstance(ALGORITHM);
		cipher.init(Cipher.DECRYPT_MODE, privateKey);
		return cipher.doFinal(encryptedData);
	}

	public static String decryptedData(String EncryptedData) throws Exception {
		// Read private key from file or provide private key string
		String privateKeyStr = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC1mY6EufVQZg0o6v1Rzf7J8lpydUGw7aBSr"
				+ "CuQFk1ngYLBHcVb0WS22XL+48PRxRDq4ltEBqxeOOuF+/ZwqJPpgcThg5ljVfVB0VfKUtv15EYfDCQu78bBo2BNF9Pi5D9lH+n"
				+ "zH61qKWbBkQPblhZYuQnSO1nu6naokJcOsiWPj9ZBbMuHGWxthcg9Y/fgECt2RYfhPSEwXy2k5CyNUQqKDjBBCdN64Psyp1PG/"
				+ "HWBxEbSZYUPvM9J8vrrQCSI0q6/vhW4j2WvmmmxqiHAfN62me0+W58utwcowY9Gie9yhMR27T3XUwvqGlwt1AbTQaQvTQIlVvB"
				+ "8qj6rg1ldo+jpAgMBAAECggEAZG+XCQUoDd1DLfw5OkMpxVsKdv8u48Gox9B9D2WmTbatME1c19lJUG+XUC18IcpR/vZN76OZN"
				+ "UtZx3KA6/HwTFb/IpJ8BRqHWG2FllqZWLd1qLo4UNVAIdxP6JNjFruR7EXoSBSe/nYDZM7lSU8K8Or16ZX1uVNnaPb+9JvGdkz"
				+ "v3jQhKuDjFPnqvdJQUkaJEegpZGYBfQCME7QRRU/mQ7Yp0N50FW+n7RhRBbVdEHSBljhs+HDHDyCEV2339hzYvnQEYWCF9t+6f"
				+ "56hg651rLumK459m/YdWGi0SB5wFnrg0xsJXi9MVR3VK5sUGhhtFSg/avg0aDTcD8taQea4YQKBgQD6BjZDIyNdHKtnaViZY1+"
				+ "ZiADBbDvJkHN2g5CYgqQdn6ReBhGOKulsmGci++ko2z1RZz4lhtkygeKRkrW6MG8y0IEpOPK2wLfTu93Ojs1gxnX0UrPRsnU08"
				+ "Vc01ZeL6h0McGv6pkGqFBNezU1WqIZyXrcg12nFLyF8958hIXVeHQKBgQC58K+Uj0jHuk71qJJ6+XS5Xda9sfY9g2aWUH28kpz"
				+ "o71q1xh7BrQAtn9Qkbt/OSIYRhgjwIiP8nGP0Yq5FTp8+b6nXV6wc/Z7Qq9BbXuNPPoPAl8W9rO+rxtjwQKVfwTnbjTkBlVPPy"
				+ "ZwSASlrEeFh1Lqhj4diP7l1zPuciGWsPQKBgEk2vncEeBuRBKRAlgA8uEbmK4p4Xj2U/iqrNhFi2BoQoHoj/soJyNbS/gihidI"
				+ "7+QW4XNtyVHHU1PrZ4jtGaZmQsvHWSkS3xFzNO5N7/6oiE3JbMWrrfiTlsyq2jS0cfishVI1OWBYs0MtHBSmmKdCd6bRFQCTMu"
				+ "1qzzDZQbOUFAoGAQA7NTo72ceibn0JOBJPARMQxYPTYcmS8iPh9+ONBr3YWeB0jJ3IkZ5NykIKqE/UkSxE0LxZz82klfmIoy7P"
				+ "EZMwvZQLNRseRWS53/6J3CSvuVAF1nFzhzPoabtq2noCBIERM6WC6mRFJ9WH1FO/6B6w0B8jcyVpO2GigHlNXQ7kCgYEAzq+rP"
				+ "TymS1wiSFa2Ur1mveOj9DsKDt7h8Q4ea684o2yD27CGWamFNzhyE0ixn3+6PIWmXboWDougAdi+WAzjbqavizXrqBesw/GPNj4"
				+ "1HbOx1mCSuavCDolMZdBmvj51vziqFIxHtcBOGRDJ1txT2Bpztrpq2o2a5s8W8xSE7AM=";

		// Convert private key back from string
		PrivateKey privateKey = privateKeyFromString(privateKeyStr);

		byte[] encryptedData = Base64.getDecoder().decode(EncryptedData);

		// Decrypt the encrypted data
		byte[] decryptedData = decrypt(encryptedData, privateKey);

		String decryptedText = new String(decryptedData, StandardCharsets.UTF_8);

		return decryptedText;
	}

}
