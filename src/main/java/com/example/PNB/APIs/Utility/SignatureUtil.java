package com.example.PNB.APIs.Utility;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class SignatureUtil {

    private static final String SALT_KEY = "your_salt_key";
    private static final String SALT_INDEX = "1"; // Example

   /* public static boolean isValidSignature(String response, String xVerifyHeader) throws Exception {
        String generatedHash = sha256(response + SALT_KEY) + "###" + SALT_INDEX;
        return generatedHash.equals(xVerifyHeader);
    }*/
    
    public static boolean isValidSignature(String base64Response, String xVerifyHeader) throws Exception {
        String decodedResponse = Base64Util.decode(base64Response);
        String generatedHash = sha256(decodedResponse + SALT_KEY) + "###" + SALT_INDEX;
        return generatedHash.equals(xVerifyHeader);
    }

    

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
