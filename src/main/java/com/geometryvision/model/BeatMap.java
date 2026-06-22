package com.geometryvision.model;

import java.util.ArrayList;
import java.util.List;

public class BeatMap {

    private final List<Double> timestamps = new ArrayList<>();

    // beatDivisor: 1 = todo beat, 2 = a cada 2 beats, etc.
    public BeatMap(double bpm, double offsetMs, double durationMs, int beatDivisor) {
        double interval = (60000.0 / bpm) * beatDivisor;
        double t = offsetMs;
        while (t < durationMs) {
            timestamps.add(t);
            t += interval;
        }
    }

    public List<Double> getTimestamps() { return timestamps; }
}
