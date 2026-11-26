package com.daviSanttana.geradorfrases.model;

public record TraducaoExterna(ResponseData responseData) {
    public record ResponseData(String translatedText) {}
}
