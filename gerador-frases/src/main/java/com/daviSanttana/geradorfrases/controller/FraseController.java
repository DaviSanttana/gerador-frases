package com.daviSanttana.geradorfrases.controller;


import com.daviSanttana.geradorfrases.model.Frase;
import com.daviSanttana.geradorfrases.service.FraseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/frases")
public class FraseController {
    private final FraseService fraseService;

    public FraseController(FraseService fraseService) {
        this.fraseService = fraseService;
    }

    @GetMapping("/aleatoria")
    public Frase obterFraseAleatoria() {
        return fraseService.obterFraseAleatoria();
    }
}
