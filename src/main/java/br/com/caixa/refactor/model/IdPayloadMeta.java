package br.com.caixa.refactor.model;

public class IdPayloadMeta {

    private String usuario;
    private String timestamp;
    private String hashComandos;

    public IdPayloadMeta() {
    }

    public IdPayloadMeta(String usuario, String timestamp,String hashComandos) {
        this.usuario = usuario;
        this.timestamp = timestamp;
        this.hashComandos = hashComandos;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getHashComandos() {
        return hashComandos;
    }

    public void setHashComandos(String hashComandos) {
        this.hashComandos = hashComandos;
    }
}
