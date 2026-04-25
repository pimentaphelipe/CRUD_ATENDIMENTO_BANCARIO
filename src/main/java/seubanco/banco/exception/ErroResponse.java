// exception/ErroResponse.java
package seubanco.banco.exception;

import java.time.LocalDateTime;

public class ErroResponse {
    private int status;
    private String erro;
    private String caminho;
    private LocalDateTime timestamp;

    // Construtor
    public ErroResponse(int status, String erro, String caminho) {
        this.status = status;
        this.erro = erro;
        this.caminho = caminho;
        this.timestamp = LocalDateTime.now();
    }

    // Getters (o Spring precisa deles para serializar o JSON)
    public int getStatus() { return status; }
    public String getErro() { return erro; }
    public String getCaminho() { return caminho; }
    public LocalDateTime getTimestamp() { return timestamp; }
}