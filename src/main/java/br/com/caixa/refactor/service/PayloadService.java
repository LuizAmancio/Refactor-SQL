package br.com.caixa.refactor.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import br.com.caixa.refactor.model.SqlPayload;
import br.com.caixa.refactor.util.GzipUtil;
import br.com.caixa.refactor.util.HashUtil;
import br.com.caixa.refactor.util.SignatureUtil;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.JSQLParserException;

@Slf4j
public class PayloadService implements IPayloadService {
	
	private static final String PATTERN_DATETIME = "yyyy-MM-dd : HH:mm:ss"; 
	private static final String NAME = "user.name";
	
	private final IValidadorSQLService validadorSQL;
	
	public PayloadService() {
	    this(new ValidadorSQLService());
	}

	public PayloadService(IValidadorSQLService validador) {
	    this.validadorSQL = validador;
	}
	
	@Override
	public SqlPayload processar(String sql) throws JSQLParserException {
		
		log.info("Iniciando processamento do payload");
		
		validadorSQL.validarComandos(sql);
		
		String usuario = System.getProperty(NAME);
		String timestamp = LocalDateTime.now().format(
		        DateTimeFormatter.ofPattern(PATTERN_DATETIME)
		);
		
		List<String> comandos = extrairComandos(sql);
		
		String comandosHash =
		        HashUtil.gerarMd5Base64(
		                String.join(";", comandos)
		        );

		String id = SignatureUtil.generate(montarPayloadID(usuario, timestamp, comandosHash));
		
		List<String> comandosCriptografados =
				comandos.stream()
				.map(GzipUtil::compactar) 
				.collect(Collectors.toList());
		
		log.info("Processamento do Payload concluída");
		
		return SqlPayload
					.builder()
						.comandos(comandosCriptografados)
						.id(id)
						.user(usuario)
						.timestamp(timestamp)
					.build();
	}
	
	private List<String> extrairComandos(String sql) {
		List<String> comandos = Arrays.stream(sql.split(";"))
				.map(s -> s.replaceAll("\\s+", " ").trim()) 
                .filter(s -> !s.isBlank())
                .collect(Collectors.toList());
		
		log.info("Comandos extraidos: {}", comandos);
		return comandos;
    }
	
	private String montarPayloadID(String usuario, String timestamp, String comandosHash) {
		return usuario + "|" + timestamp + "|" + comandosHash;
	}

}
