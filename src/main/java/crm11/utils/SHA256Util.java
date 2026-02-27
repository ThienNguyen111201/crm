package crm11.utils;

import java.security.MessageDigest;

public class SHA256Util {
	public static String sha256(String data) {
	    try {
	        MessageDigest md = MessageDigest.getInstance("SHA-256");
	        byte[] hashBytes = md.digest(data.getBytes("UTF-8"));

	        StringBuilder sb = new StringBuilder();
	        for (byte b : hashBytes) {
	            sb.append(String.format("%02x", b));
	        }
	        return sb.toString();
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}
}
