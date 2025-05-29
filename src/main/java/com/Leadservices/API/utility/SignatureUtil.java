package com.Leadservices.API.utility;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class SignatureUtil {

	private static final String SALT_KEY = "your_salt_key";
	private static final String SALT_INDEX = "1"; // Can be externalized if needed

	/**
	 * Validates the X-Verify header using a decoded base64 payload.
	 *
	 * @param base64Response Base64-encoded response string
	 * @param xVerifyHeader  X-Verify header received from client
	 * @return true if signature matches; false otherwise
	 * @throws Exception if hashing fails
	 */
	public static boolean isValidSignature(String base64Response, String xVerifyHeader) throws Exception {
	    String decodedResponse = Base64Util.decode(base64Response);
	    String generatedHash = sha256(decodedResponse + SALT_KEY) + "###" + SALT_INDEX;
	    return generatedHash.equals(xVerifyHeader);
	}

	/**
	 * Generates SHA-256 hash of input data.
	 *
	 * @param data input string
	 * @return hex string of SHA-256 hash
	 * @throws Exception if hashing algorithm is not found
	 */
	private static String sha256(String data) throws Exception {
	    MessageDigest digest = MessageDigest.getInstance("SHA-256");
	    byte[] encodedHash = digest.digest(data.getBytes(StandardCharsets.UTF_8));
	    StringBuilder hexString = new StringBuilder();
	    for (byte b : encodedHash) {
	        hexString.append(String.format("%02x", b));
	    }
	    return hexString.toString();
	}

}
