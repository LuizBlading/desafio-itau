package itau.desafio.desafio_itau.model;

import java.time.OffsetDateTime;

public class Transaction {

    private final double valor;
    private final OffsetDateTime dataHora;

    public Transaction(final double valor,final OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}
