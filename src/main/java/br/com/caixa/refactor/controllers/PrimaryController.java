package br.com.caixa.refactor.controllers;

import br.com.caixa.refactor.exception.SqlValidationException;
import br.com.caixa.refactor.model.SqlPayload;
import br.com.caixa.refactor.service.IPayloadService;
import br.com.caixa.refactor.service.PayloadService;
import br.com.caixa.refactor.util.AlertUtil;
import br.com.caixa.refactor.util.JsonUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.JSQLParserException;

@Slf4j
public class PrimaryController {

	@FXML
	private TextArea txtSql;
	
	@FXML
	private TextArea txtResultado;
	
	@FXML
	private Button btnCopiarJson;
	
	private final IPayloadService service = new PayloadService();
	
	@FXML
	private void gerarJson() {
		try {
			String sql = txtSql.getText();
			
			SqlPayload payload = service.processar(sql);
			
			txtResultado.setText(JsonUtil.toJson(payload));	
			btnCopiarJson.setVisible(true);
			btnCopiarJson.setManaged(true);
			
		}catch (SqlValidationException e) {
	        AlertUtil.aviso("SQL Inválido", e.getMessage());
	        log.warn("Falha de validação: {}", e.getMessage());
	    }catch (JSQLParserException e) {
	    	AlertUtil.erro("Falha na Estrutura do SQL", "Por favor, revise os comandos informados");
	    	log.error("Erro na estrutura do SQL",e);
	    	e.printStackTrace();
		}catch (Exception e) {
	        AlertUtil.erro("Situação não esperada", e.getMessage());
	        log.error("Erro inesperado ao processar SQL",e);
	    	e.printStackTrace();
	    }
	}
	
	@FXML
	private void copiarJSON() {
		// Json gerado
		String texto = txtResultado.getText();
		
		if (texto != null && !texto.isEmpty()) {
			// Cria o conteúdo e envia para a área de transferência
			Clipboard clipboard = Clipboard.getSystemClipboard();
			ClipboardContent content = new ClipboardContent();
			content.putString(texto);
			clipboard.setContent(content);
			
			limparCampos();
			txtSql.clear();
		}
		
	}
	
	@FXML
	public void initialize() {

		txtSql.textProperty().addListener((obs, oldValue, newValue) -> {
			limparCampos();
		});
	}
	
	private void limparCampos() {
		btnCopiarJson.setVisible(false);
		btnCopiarJson.setManaged(false);
		txtResultado.clear();
	}
}

