package br.com.caixa.refactor.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.caixa.refactor.exception.SqlValidationException;
import br.com.caixa.refactor.model.SqlPayload;
import br.com.caixa.refactor.util.GzipUtil;
import br.com.caixa.refactor.util.HashUtil;
import br.com.caixa.refactor.util.SignatureUtil;

@ExtendWith(MockitoExtension.class)
class PayloadServiceTest {
	
	@Mock
	private IValidadorSQLService validadorSQL;
	
	private PayloadService payloadService;
	
	@BeforeEach
	void setup() {
		payloadService = new PayloadService(validadorSQL);
	}
	
	
	@Test
	void deveProcessarComSucesso() throws Exception {
		
		String sql = """
	                INSERT INTO CLIENTE (ID, NOME)
	                VALUES (1, 'Luiz');
	                """;
		
		SqlPayload payload = payloadService.processar(sql);
		
		verify(validadorSQL).validarComandos(sql);
		
		assertNotNull(payload);
		assertNotNull(payload.getId());
		assertNotNull(payload.getTimestamp());
		assertNotNull(payload.getUser());
		
		assertEquals(System.getProperty("user.name"), payload.getUser());
		
		assertEquals(1, payload.getComandos().size());
		
		assertFalse(payload.getComandos().get(0).isBlank());
	}
	
	@Test
    void deveProcessarMultiplosComandos() throws Exception {

        String sql = """
                INSERT INTO CLIENTE (ID, NOME)
                VALUES (1, 'Luiz');

                UPDATE CLIENTE
                SET NOME = 'Maria'
                WHERE ID = 1;
                """;

        SqlPayload payload = payloadService.processar(sql);

        verify(validadorSQL).validarComandos(sql);

        List<String> comandos = payload.getComandos();

        assertEquals(2, comandos.size());

        assertNotEquals(comandos.get(0), comandos.get(1));
    }
	
	@Test
	void devePropagarExcecaoDoValidador() throws Exception {
		
		String sql = "UPDATE CLIENTE SET NOME='Teste'";
		
		doThrow(new SqlValidationException("UPDATE sem WHERE"))
					.when(validadorSQL)
					.validarComandos(sql);
		
		assertThrows(SqlValidationException.class,
				() -> payloadService.processar(sql));
		
		verify(validadorSQL).validarComandos(sql);
	}
	
	@Test
	@DisplayName("Deve gerar um ID que possa ser validado posteriormente")
    void deveGerarIdValido() throws Exception {
		String sql = """
                INSERT INTO CLIENTE (ID)
                VALUES (1);
                """;
		
		SqlPayload payload = payloadService.processar(sql);
		
		assertNotNull(payload.getId());
		assertFalse(payload.getId().isBlank());
		
		// Recupera e descompacta os comados
		String comandos = payload.getComandos()
				.stream()
				.map(GzipUtil::descompactar)
				.collect(Collectors.joining(";"));
		
		String comandosHash = HashUtil.gerarMd5Base64(String.join(";", comandos));
		String comparativo = payload.getUser() + "|" + payload.getTimestamp() + "|" +  comandosHash;
		
		assertTrue(SignatureUtil.isSameID(payload.getId(), comparativo));
    }
	
	@Test
	void deveGerarTimestamp() throws Exception {
		
		String sql = """
                INSERT INTO CLIENTE (ID)
                VALUES (1);
                """;
		
		SqlPayload payload = payloadService.processar(sql);
		
		assertNotNull(payload.getTimestamp());
		assertFalse(payload.getTimestamp().isBlank());
	}
	
	@Test
	void deveCriptografarComandos() throws Exception {
		
		String sql = """
                INSERT INTO CLIENTE (ID)
                VALUES (1);
                """;
		
		SqlPayload payload = payloadService.processar(sql);
		
		String comandoOriginal = "INSERT INTO CLIENTE (ID) VALUES (1)";
		
		assertNotEquals(comandoOriginal, payload.getComandos().get(0));
	}

}
