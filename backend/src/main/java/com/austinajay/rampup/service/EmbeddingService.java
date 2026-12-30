package com.austinajay.rampup.service;

import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

    private static final int DIMENSIONS = 64;

    public double[] embed(String text) {
        double[] vector = new double[DIMENSIONS];
        if (text == null || text.isBlank()) {
            return vector;
        }
        String[] tokens = text.toLowerCase(Locale.ROOT).split("[^a-z0-9]+");
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            int bucket = Math.floorMod(token.hashCode(), DIMENSIONS);
            vector[bucket] += 1.0;
        }
        double norm = 0.0;
        for (double v : vector) {
            norm += v * v;
        }
        if (norm > 0.0) {
            double inv = 1.0 / Math.sqrt(norm);
            for (int i = 0; i < DIMENSIONS; i++) {
                vector[i] *= inv;
            }
        }
        return vector;
    }

    public double cosineSimilarity(double[] a, double[] b) {
        if (a == null || b == null || a.length != b.length) {
            return 0.0;
        }
        double dot = 0.0;
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i];
        }
        return dot;
    }
}
