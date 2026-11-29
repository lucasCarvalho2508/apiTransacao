package com.lucasCarvalho2508.desafioItau.business.service;

import com.lucasCarvalho2508.desafioItau.controller.dto.TransacaoRequestDTO;
import com.lucasCarvalho2508.desafioItau.infrastructure.exeption.UnprocessebleEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransacaoService {

    private final List<TransacaoRequestDTO> transacoes = new ArrayList<>();

    public void salvarTransacao(TransacaoRequestDTO transacaoRequestDTO) {

        log.info("Iniciando o processo de salvamento da transação");
        if( transacaoRequestDTO.dataHora().isAfter(OffsetDateTime.now()) ) {
            log.error("Data e hora da transação não pode ser futura");
            throw new UnprocessebleEntity("Data e hora da transação não pode ser futura");
        }

        if( transacaoRequestDTO.valor() < 0 ) {
            log.error("Valor da transação não pode ser menor que zero");
            throw new UnprocessebleEntity("Valor da transação não pode ser menor que zero");
        }

        transacoes.add(transacaoRequestDTO);
    }

    public void limparTransacoes() {
        log.info("Iniciando o processo de limpeza das transações");
        transacoes.clear();
    }

    public List<TransacaoRequestDTO> buscarTransacoes(Integer intervaloBusca) {

        OffsetDateTime dataHora = OffsetDateTime.now().minusSeconds(intervaloBusca);
        return transacoes.stream()
                .filter(transacao -> transacao.dataHora().isAfter(dataHora))
                .toList();
    }
}
