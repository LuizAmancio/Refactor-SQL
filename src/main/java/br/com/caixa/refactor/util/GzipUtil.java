package br.com.caixa.refactor.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class GzipUtil {

	/**
	 * Compacta uma String utilizando GZIP e codifica em Base64.
	 */
	public static String compactar(String texto) {
		
		try {
			
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			
			try (GZIPOutputStream gzip =
					new GZIPOutputStream(baos)) {
				
				gzip.write(texto.getBytes(StandardCharsets.UTF_8));
			}
			
			return Base64.getEncoder()
					.encodeToString(baos.toByteArray());
			
		} catch (IOException e) {
			throw new RuntimeException("Erro ao compactar texto.", e);
		}
	}
	
	/**
	 * Recupera uma String compactada em GZIP + Base64.
	 */
	public static String descompactar(String textoCompactado) {
		
		try {
			
			byte[] dados =
					Base64.getDecoder().decode(textoCompactado);
			
			ByteArrayInputStream bais =
					new ByteArrayInputStream(dados);
			
			try (GZIPInputStream gzip =
					new GZIPInputStream(bais)) {
				
				return new String(
						gzip.readAllBytes(),
						StandardCharsets.UTF_8
						);
			}
			
		} catch (IOException e) {
			throw new RuntimeException("Erro ao descompactar texto.", e);
		}
	}
}
