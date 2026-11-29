package com.lucasCarvalho2508.desafioItau.business.service;

import com.lucasCarvalho2508.desafioItau.controller.dto.EstatisticaDTO;
import com.lucasCarvalho2508.desafioItau.controller.dto.TransacaoRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EstatisticaService {

    private final TransacaoService transacaoService;

    public EstatisticaDTO calcularEstatisticas(Integer intervaloBusca) {
        log.info("Iniciando o processo de cálculo das estatísticas");
        List<TransacaoRequestDTO> transacoes = transacaoService.buscarTransacoes(intervaloBusca);

        DoubleSummaryStatistics estatisticas = transacoes.stream()
                .mapToDouble(TransacaoRequestDTO::valor)
                .summaryStatistics();

        log.info("Estatísticas calculadas: count={}, sum={}, avg={}, min={}, max={} pelo intervalo de busca de {} segundos",
                estatisticas.getCount(),
                estatisticas.getSum(),
                estatisticas.getAverage(),
                estatisticas.getMin(),
                estatisticas.getMax(),
                intervaloBusca);

        return new EstatisticaDTO(
                estatisticas.getCount() > 0 ? (int) estatisticas.getCount() : 0,
                estatisticas.getCount() > 0 ? estatisticas.getSum() : 0.0,
                estatisticas.getCount() > 0 ? estatisticas.getAverage() : 0.0,
                estatisticas.getCount() > 0 ? estatisticas.getMin() : 0.0,
                estatisticas.getCount() > 0 ? estatisticas.getMax() : 0.0
        );
    }


}
