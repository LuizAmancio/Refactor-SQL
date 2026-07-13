package br.com.caixa.refactor.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ConfigLoader {
    private static final Properties properties = new Properties();
    private static final String FILE = "config.properties";

    static {
        // Tenta ler o arquivo "config.properties" localizado na mesma pasta do .jar
        try (InputStream input = new FileInputStream(FILE)) {
            properties.load(input);
        } catch (IOException ex) {
        	 System.err.println("AVISO: Arquivo config.properties não encontrado! Buscando nas variáveis de SO.");
             log.warn("AVISO: Arquivo config.properties não encontrado! Buscando nas variáveis de SO.");
        }
    }

    public static String getSecret() {
        return properties.getProperty("REFACTOR_SECRET", System.getenv("REFACTOR_SECRET"));
    }
}
