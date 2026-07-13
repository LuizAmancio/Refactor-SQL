package br.com.caixa.refactor.util;

import br.com.caixa.refactor.exception.SqlValidationException;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.Statements;
import net.sf.jsqlparser.statement.insert.Insert;
import net.sf.jsqlparser.statement.update.Update;

/**
 * Classe para validar Comandos SQL informados utilizando JSQLPARSER
 * 
 * @author Luiz Amancio 
 * @since 06/06/2026
 */
public class ValidadorSqlUtil {


    public static void validarComandos(String sqlInput) throws JSQLParserException {
        try {
        	
        	Statements statements = CCJSqlParserUtil.parseStatements(sqlInput);

            if (statements == null || statements.isEmpty() || statements.size() > 30) {
                throw new SqlValidationException("Por favor informe de 1 a 30 comandos.");
            }

        	for (Statement statement : statements) {

        	    if (statement instanceof Update update) {
        	        validarUpdate(update);
        	    }else if (statement instanceof Insert insert) {
        	        validarInsert(insert);
        	    }else {
        	    	throw new SqlValidationException("Tipo de comando rejeitado. Apenas INSERT e UPDATE são aceitos.");
        	    }
        	}

        } catch (JSQLParserException e) {
            throw new JSQLParserException("Erro de sintaxe SQL: " + e.getMessage(), e);
        }
    }

    private static void validarInsert(Insert insert) {
        // Garante que o INSERT define as colunas explicitamente (ex: INSERT INTO t (col1) VALUES (1))
        if (insert.getColumns() == null || insert.getColumns().isEmpty() || insert.getValues() == null || insert.getValues().getExpressions().isEmpty()) {
            throw new SqlValidationException("INSERT inválido! Especifique explicitamente as colunas/valores no INSERT.");
        }
        
        if(insert.getColumns().size() != insert.getValues().getExpressions().size()) {
        	throw new SqlValidationException("INSERT inválido! Columns ou Values informados de forma inválida");
        }
    }

    private static void validarUpdate(Update update) {
        // Impede UPDATE sem cláusula WHERE
        if (update.getWhere() == null) {
            throw new SqlValidationException("UPDATE sem cláusula WHERE detectado. Por favor, certifique-se do comando.");
        }

        // Inspeção do WHERE contra Tautologia (Ex: WHERE 1=1 ou WHERE status = status)
        Expression expressaoWhere = update.getWhere();
        if (ehTautologia(expressaoWhere)) {
            throw new SqlValidationException("Expressão lógica maliciosa (sempre verdadeira) no WHERE.");
        }
    }

    private static boolean ehTautologia(Expression where) {
        // Normaliza a expressão para evitar bypass por espaços ou caixa de texto
        String expressaoLimpa = where.toString().toLowerCase().replaceAll("\\s+", "");
        
        // Padrões clássicos de injeção bypass
        if (expressaoLimpa.contains("1=1") || expressaoLimpa.contains("ortrue")) {
            return true;
        }

        // Validação estrutural: detecta se estão comparando o mesmo campo (ex: "nome=nome")
        String[] partes = expressaoLimpa.split("=");
        if (partes.length == 2) {
            return partes[0].equals(partes[1]);
        }

        return false;
    }
}
