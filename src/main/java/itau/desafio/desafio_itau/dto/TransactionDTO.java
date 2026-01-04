package itau.desafio.desafio_itau.dto;

import java.time.OffsetDateTime;

import jakarta.annotation.Nonnull;

public record TransactionDTO(@Nonnull double valor,@Nonnull OffsetDateTime dataHora) {}
