package br.com.caixa.refactor.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Classe Util para geração e validação de Assinaturas Digitais (Stateless).
 * 
 * <p>Esta classe implementa o algoritmo HMAC-SHA256 para garantir a integridade
 * e autenticidade de payloads trafegados entre sistemas desconectados.</p>
 * 
 * @author Luiz Amancio
 * @since 2026
 */
public final class SignatureUtil {

	private static final String ALGORITHM = "HmacSHA256";
	private static final String SECRET = ConfigLoader.getSecret();
	
	public static String generate(String payload) {
		
		try {
			
			Mac mac = Mac.getInstance(ALGORITHM);
			
			if(SECRET == null) {
				throw new RuntimeException("Chave SECRET não encontrada no Sistema!");
			}
			
			SecretKeySpec secretKey =
					new SecretKeySpec(
							SECRET.getBytes(StandardCharsets.UTF_8),
							ALGORITHM
							);
			
			mac.init(secretKey);
			
			byte[] hash =
					mac.doFinal(
							payload.getBytes(StandardCharsets.UTF_8)
							);
			
			return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
			
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public static boolean isSameID(String idOriginal, String comparativa ) {
		if (idOriginal == null || comparativa == null) return false;
		
		byte[] idOriginalBytes = idOriginal.getBytes(StandardCharsets.UTF_8);
		byte[] comparativaBytes = generate(comparativa).getBytes(StandardCharsets.UTF_8);
		
		return MessageDigest.isEqual(idOriginalBytes, comparativaBytes);
	}
}
