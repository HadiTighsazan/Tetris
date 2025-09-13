package com.mycompany.tetris.confing;

import java.util.*;

public class TetrominoConfigLoader {
    public static Map<String, List<List<Integer>>> loadDefaultRotationMap() {
        Map<String, List<List<Integer>>> m = new LinkedHashMap<>();
        m.put("I", List.of(
                List.of(0,1, 1,1, 2,1, 3,1),
                List.of(2,0, 2,1, 2,2, 2,3)
        ));
        m.put("O", List.of(List.of(1,0, 2,0, 1,1, 2,1)));
        m.put("T", List.of(
                List.of(1,0, 0,1, 1,1, 2,1),
                List.of(1,0, 1,1, 1,2, 2,1),
                List.of(0,1, 1,1, 2,1, 1,2),
                List.of(1,0, 0,1, 1,1, 1,2)
        ));
        m.put("S", List.of(
                List.of(1,0, 2,0, 0,1, 1,1),
                List.of(1,0, 1,1, 2,1, 2,2)
        ));
        m.put("Z", List.of(
                List.of(0,0, 1,0, 1,1, 2,1),
                List.of(2,0, 1,1, 2,1, 1,2)
        ));
        m.put("J", List.of(
                List.of(0,0, 0,1, 1,1, 2,1),
                List.of(1,0, 2,0, 1,1, 1,2),
                List.of(0,1, 1,1, 2,1, 2,2),
                List.of(1,0, 1,1, 0,2, 1,2)
        ));
        m.put("L", List.of(
                List.of(2,0, 0,1, 1,1, 2,1),
                List.of(1,0, 1,1, 1,2, 2,2),
                List.of(0,1, 1,1, 2,1, 0,2),
                List.of(0,0, 1,0, 1,1, 1,2)
        ));
        return m;
    }
}