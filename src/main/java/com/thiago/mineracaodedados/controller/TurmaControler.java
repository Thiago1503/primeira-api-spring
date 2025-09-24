package com.thiago.mineracaodedados.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/turmas")

public class TurmaControler {
    @GetMapping("/nome")
    @ResponseStatus(HttpStatus.OK)
    public String buscarnometurma(){
        return "T03N Mineracao de Dados";
    }
    
    @GetMapping("/alunos")
    @ResponseStatus(HttpStatus.OK)
    public int buscaralunosturma(){
        return 600;
    }
    
}
    