package br.com.caixa.refactor.service;

import br.com.caixa.refactor.model.SqlPayload;
import net.sf.jsqlparser.JSQLParserException;

public interface IPayloadService {
	public SqlPayload processar(String sql) throws JSQLParserException;
}
