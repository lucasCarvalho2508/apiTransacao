package com.lucasCarvalho2508.desafioItau.controller;

import com.lucasCarvalho2508.desafioItau.business.service.EstatisticaService;
import com.lucasCarvalho2508.desafioItau.controller.dto.EstatisticaDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/estatistica")
public class EstatisticasController {

    private final EstatisticaService estatisticaService;

    public EstatisticasController(EstatisticaService estatisticaService) {
        this.estatisticaService = estatisticaService;
    }

    public ResponseEntity<EstatisticaDTO> obterEstatisticas(
            @RequestParam(value =  "intervaloBusca",required = false, defaultValue = "60") Integer intervaloBusca) {

        return ResponseEntity.ok(
                estatisticaService.calcularEstatisticas(intervaloBusca));
    }
}
