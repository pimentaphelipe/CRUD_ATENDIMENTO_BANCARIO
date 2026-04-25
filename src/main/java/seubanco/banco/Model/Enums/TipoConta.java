package seubanco.banco.Model.Enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TipoConta {
        CORRENTE,
        POUPANCA;
        @JsonCreator
        public static TipoConta fromString(String value) {
        return TipoConta.valueOf(value.toUpperCase());
    }
}

