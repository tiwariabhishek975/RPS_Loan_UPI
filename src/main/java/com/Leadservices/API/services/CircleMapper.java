package com.Leadservices.API.services;

import java.util.HashMap;
import java.util.Map;

public class CircleMapper {
    private static final Map<String, String> CIRCLE_MAPPING = new HashMap<>();
    
    static {
        CIRCLE_MAPPING.put("Gujrat", "Gujarat");
        CIRCLE_MAPPING.put("J&K", "Jammu Kashmir");
        CIRCLE_MAPPING.put("NorthEast", "North East");
        CIRCLE_MAPPING.put("Tamilnadu", "Tamil Nadu");
        CIRCLE_MAPPING.put("Uttar Pradesh (East)", "UP East");
        CIRCLE_MAPPING.put("Uttar Pradesh (West)", "UP West");
        CIRCLE_MAPPING.put("Uttaranchal", "Uttarakhand");
        CIRCLE_MAPPING.put("WestBengal", "West Bengal");
    }

    public static String mapCircle(String circle) {
        if (circle == null || circle.isEmpty()) {
            return circle;
        }
        String trimmedCircle = circle.trim();
        return CIRCLE_MAPPING.getOrDefault(trimmedCircle, trimmedCircle);
    }
}