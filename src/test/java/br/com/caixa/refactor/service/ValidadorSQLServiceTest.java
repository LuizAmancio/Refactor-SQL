package br.com.caixa.refactor.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.caixa.refactor.exception.SqlValidationException;
import net.sf.jsqlparser.JSQLParserException;

class ValidadorSQLServiceTest {
	
	private IValidadorSQLService service;

    @BeforeEach
    void setup() {
        service = new ValidadorSQLService();
    }
	
	@Test
    void deveValidarInsertValido() {

        String sql = """
                INSERT INTO CLIENTE (ID, NOME)
                VALUES (1, 'Luiz');
                """;

        assertDoesNotThrow(() -> service.validarComandos(sql));
    }
	
	@Test
	void deveValidarUpdateValido() {
		
		String sql = """
	                UPDATE CLIENTE
	                SET NOME = 'Luiz'
	                WHERE ID = 1;
	                """;
		
		assertDoesNotThrow(() ->
		service.validarComandos(sql));
	}
	
	@Test
	void deveValidarMultiplosComandosValidos() {
		
		String sql = """
	                INSERT INTO CLIENTE (ID, NOME)
	                VALUES (1, 'Luiz');
				
	                UPDATE CLIENTE
	                SET NOME = 'Maria'
	                WHERE ID = 1;
	                """;
		
		assertDoesNotThrow(() -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarUpdateSemWhere() {
		
		String sql = """
	                UPDATE CLIENTE
	                SET NOME = 'Luiz';
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarWhereUmIgualUm() {
		
		String sql = """
	                UPDATE CLIENTE
	                SET NOME = 'Luiz'
	                WHERE 1 = 1;
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarComparacaoMesmoCampo() {
		
		String sql = """
	                UPDATE CLIENTE
	                SET NOME = 'Luiz'
	                WHERE NOME = NOME;
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarInsertSemColunas() {
		
		String sql = """
	                INSERT INTO CLIENTE
	                VALUES (1,'Luiz');
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarQuantidadeDiferenteColunasValores() {
		
		String sql = """
	                INSERT INTO CLIENTE (ID, NOME)
	                VALUES (1);
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarDelete() {
		
		String sql = """
	                DELETE FROM CLIENTE
	                WHERE ID = 1;
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarSelect() {
		
		String sql = """
	                SELECT *
	                FROM CLIENTE;
	                """;
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveRejeitarSqlInvalido() {
		
		String sql = """
	                UPDATE UPDATE UPDATE
	                """;
		
		assertThrows(JSQLParserException.class, () -> service.validarComandos(sql));
	}
	
	@Test
	void deveAceitarTrintaComandos() {
		
		StringBuilder sql = new StringBuilder();
		
		for (int i = 1; i <= 30; i++) {
			sql.append("""
	                    INSERT INTO CLIENTE (ID, NOME)
	                    VALUES (1,'Luiz');
	                    """);
		}
		
		assertDoesNotThrow(() -> service.validarComandos(sql.toString()));
	}
	
	@Test
	void deveRejeitarMaisDeTrintaComandos() {
		
		StringBuilder sql = new StringBuilder();
		
		for (int i = 1; i <= 31; i++) {
			sql.append("""
	                    INSERT INTO CLIENTE (ID, NOME)
	                    VALUES (1,'Luiz');
	                    """);
		}
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(sql.toString()));
	}
	
	@Test
	void deveRejeitarComandoVazio() {
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(""));
	}
	@Test
	void deveRejeitarNull() {
		
		assertThrows(SqlValidationException.class, () -> service.validarComandos(null));
	}

}
