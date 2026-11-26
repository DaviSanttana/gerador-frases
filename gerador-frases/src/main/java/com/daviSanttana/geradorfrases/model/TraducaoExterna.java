package com.daviSanttana.geradorfrases.model;

import java.util.List;

public record TraducaoExterna(List<Sentenca> sentences) {
    public record Sentenca(String trans) {}
}
