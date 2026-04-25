package seubanco.banco.Model.Enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum StatusConta {
    ATIVA,
    BLOQUEADA,
    ENCERRADA;
    @JsonCreator
        public static StatusConta fromString(String value) {
        return StatusConta.valueOf(value.toUpperCase());
    }

}