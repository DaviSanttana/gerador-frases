package com.daviSanttana.geradorfrases.service;


import com.daviSanttana.geradorfrases.model.Frase;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class FraseService {
    private final Random random = new Random();

    private final List<Frase> frases = List.of(
            new Frase("Havendo amor, pode-se viver, mesmo sem felicidade", "Fiódor Dostoiévski", 1848),
            new Frase("Não mude, continue a me amar, não deixe minha memória apagar-se em você, e essa certeza em seu amor será para mim o que me manterá vivo.", "Fiódor Dostoiévski", 1847),
            new Frase("O amor consiste no direito que o objeto do amor concede, espontaneamente, ao outro de exercer uma tirania sobre ele.", "Fiódor Dostoiévski", 1880),
            new Frase("Amar alguém significa querer envelhecer com essa pessoa", "Fiódor Dostoiévski", null),
            new Frase("O que é o inferno? Eu sustento que é o sofrimento de não ser mais capaz de amar.", "Fiódor Dostoiévski", 1880)
    );


    public Frase obterFraseAleatoria(){
        int indice = random.nextInt(frases.size());
        return frases.get(indice);
    }
}
