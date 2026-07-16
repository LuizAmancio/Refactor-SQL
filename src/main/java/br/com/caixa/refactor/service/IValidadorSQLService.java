package br.com.caixa.refactor.service;

import net.sf.jsqlparser.JSQLParserException;

public interface IValidadorSQLService {
	void validarComandos(String sql) throws JSQLParserException;
}
