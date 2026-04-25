// handler/GlobalExceptionHandler.java
package seubanco.banco.handler;

import seubanco.banco.exception.ContaNaoEncontradaException;
import seubanco.banco.exception.ErroResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ContaNaoEncontradaException.class)
    public ResponseEntity<ErroResponse> handleContaNaoEncontrada(
            ContaNaoEncontradaException ex,
            HttpServletRequest request) {

        logger.error("Conta não encontrada: {} - URI: {}", ex.getMessage(), request.getRequestURI());
        
        ErroResponse erro = new ErroResponse(
                404,
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResponse> handleRuntimeException(
            RuntimeException ex,
            HttpServletRequest request) {

        logger.error("Erro na execução: {} - URI: {}", ex.getMessage(), request.getRequestURI());
        
        ErroResponse erro = new ErroResponse(
                400,
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }
}