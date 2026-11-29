package com.lucasCarvalho2508.desafioItau.infrastructure.exeption;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
public class UnprocessebleEntity extends RuntimeException {
    public UnprocessebleEntity(String message) {
        super(message);
    }
}
