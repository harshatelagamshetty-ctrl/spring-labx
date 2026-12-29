package com.SpringAI.demo.embeddings;

public record EmbeddingResult (
        String text,
        int dimensions,
        float[] vector
){
}
