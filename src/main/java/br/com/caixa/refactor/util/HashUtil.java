package br.com.caixa.refactor.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

public class HashUtil {

	 public static String gerarMd5Base64(String texto) {
		 try {
			 MessageDigest md = MessageDigest.getInstance("MD5");
			 
			 byte[] hash = md.digest(texto.getBytes(StandardCharsets.UTF_8));
			 
			 return Base64.getEncoder().encodeToString(hash);
			 
		 } catch (Exception e) {
			 throw new RuntimeException(e);
		 }
	 }
}
