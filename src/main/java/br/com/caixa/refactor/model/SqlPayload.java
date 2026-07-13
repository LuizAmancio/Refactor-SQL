package br.com.caixa.refactor.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SqlPayload {
	
	private String id;
	private String user;
	private String timestamp;
	
	private List<String> comandos;
	
}
