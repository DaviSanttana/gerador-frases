package com.daviSanttana.geradorfrases.service;


import com.daviSanttana.geradorfrases.model.Frase;
import com.daviSanttana.geradorfrases.model.QuoteExterna;
import com.daviSanttana.geradorfrases.model.TraducaoExterna;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Random;

@Service
public class FraseService {
    private final Random random = new Random();

    private final RestClient restClient = RestClient.create();

    private final List<Frase> frases = List.of(
            new Frase("Havendo amor, pode-se viver, mesmo sem felicidade", "Fiódor Dostoiévski", 1848),
            new Frase("Não mude, continue a me amar, não deixe minha memória apagar-se em você, e essa certeza em seu amor será para mim o que me manterá vivo.", "Fiódor Dostoiévski", 1847),
            new Frase("O amor consiste no direito que o objeto do amor concede, espontaneamente, ao outro de exercer uma tirania sobre ele.", "Fiódor Dostoiévski", 1880),
            new Frase("Amar alguém significa querer envelhecer com essa pessoa", "Fiódor Dostoiévski", null),
            new Frase("O que é o inferno? Eu sustento que é o sofrimento de não ser mais capaz de amar.", "Fiódor Dostoiévski", 1880)
    );


    public Frase obterFraseAleatoria(){
        try {
            QuoteExterna externa = restClient.get().
                    uri("https://dummyjson.com/quotes/random").
                    retrieve().
                    body(QuoteExterna.class);

            if (externa != null){
                String textoTraduzido = traduzirParaPortugues(externa.quote());
                return new Frase(textoTraduzido, externa.author(), null);
            }
        }catch (Exception e){
        }
        int indice = random.nextInt(frases.size());
        return frases.get(indice);
    }

    private String traduzirParaPortugues(String textoIngles) {
        try {
            TraducaoExterna resposta = restClient.get()
                    .uri("\"https://api.mymemory.translated.net/get?q={texto}&langpair=en|pt-BR&de=batatovisk0330@gmail.com", textoIngles)
                    .retrieve()
                    .body(TraducaoExterna.class);

            if (resposta != null && resposta.responseData() != null) {
                return resposta.responseData().translatedText();
            }
        } catch (Exception e) {
            System.err.println("Erro ao traduzir frase: " + e.getMessage());
        }
        return textoIngles;
    }

}
