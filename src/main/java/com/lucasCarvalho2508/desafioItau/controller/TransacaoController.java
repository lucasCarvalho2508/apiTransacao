package com.lucasCarvalho2508.desafioItau.controller;

import com.lucasCarvalho2508.desafioItau.business.service.TransacaoService;
import com.lucasCarvalho2508.desafioItau.controller.dto.TransacaoRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transacao")
public class TransacaoController {

    public final TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<Void> criarTransacao(@RequestBody TransacaoRequestDTO transacaoRequestDTO) {

        transacaoService.salvarTransacao(transacaoRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @DeleteMapping
    public ResponseEntity<Void> deletarTransacoes() {

        transacaoService.limparTransacoes();
        return ResponseEntity.ok().build();
    }


}
