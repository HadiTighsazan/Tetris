package com.mycompany.tetris.util;

import com.mycompany.tetris.model.Point;
import java.util.*;

public class RotationStateConverter {
    public static Map<String, List<Point[]>> convert(Map<String, List<List<Integer>>> raw) {
        Map<String, List<Point[]>> out = new HashMap<>();
        for (String id : raw.keySet()) {
            List<Point[]> states = new ArrayList<>();
            for (List<Integer> coords : raw.get(id)) {
                Point[] pts = new Point[4];
                for (int i = 0; i < 4; i++) pts[i] = new Point(coords.get(i*2), coords.get(i*2+1));
                states.add(pts);
            }
            out.put(id, Collections.unmodifiableList(states));
        }
        return Collections.unmodifiableMap(out);
    }
}