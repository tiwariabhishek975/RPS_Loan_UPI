package com.Leadservices.API.services;

import java.util.*;

public class OperatorMapper {
    private static final Map<String, String> OPERATOR_MAPPING = new HashMap<>();
    private static final Map<String, String> CASE_INSENSITIVE_MAPPING = new HashMap<>();
    private static final Map<String, List<String>> REVERSE_MAPPING = new HashMap<>();

    static {
        OPERATOR_MAPPING.put("vi", "Vodafone Idea");
    	OPERATOR_MAPPING.put("Vi", "vodofone idea");
        //OPERATOR_MAPPING.put("vodafone", "Vodafone Idea");
        //OPERATOR_MAPPING.put("idea", "Vodafone Idea");
        //OPERATOR_MAPPING.put("voda", "Vodafone Idea");
        OPERATOR_MAPPING.put("AIRTEL", "airtel");
        OPERATOR_MAPPING.put("MTNL", "mtnl");
        OPERATOR_MAPPING.put("BSNL", "bsnl");
        OPERATOR_MAPPING.put("Jio", "jio");
        OPERATOR_MAPPING.put("JIO", "jio");
        // Create case-insensitive mapping
        for (Map.Entry<String, String> entry : OPERATOR_MAPPING.entrySet()) {
            CASE_INSENSITIVE_MAPPING.put(entry.getKey().toLowerCase(), entry.getValue());
        }
        
        // Create reverse mapping for lookup
        createReverseMapping();
    }

    private static void createReverseMapping() {
        // Group all aliases by their mapped standard name
        for (Map.Entry<String, String> entry : OPERATOR_MAPPING.entrySet()) {
            String alias = entry.getKey();
            String standardName = entry.getValue();
            
            REVERSE_MAPPING.computeIfAbsent(standardName, k -> new ArrayList<>()).add(alias);
            
            // Also add the standard name itself as a possible stored name
            if (!REVERSE_MAPPING.get(standardName).contains(standardName)) {
                REVERSE_MAPPING.get(standardName).add(standardName);
            }
        }
        
        // Also handle case-insensitive versions
        for (Map.Entry<String, String> entry : CASE_INSENSITIVE_MAPPING.entrySet()) {
            String alias = entry.getKey();
            String standardName = entry.getValue();
            
            REVERSE_MAPPING.computeIfAbsent(standardName, k -> new ArrayList<>()).add(alias);
            // Add capitalized versions
            REVERSE_MAPPING.get(standardName).add(alias.toUpperCase());
            REVERSE_MAPPING.get(standardName).add(capitalizeFirstLetter(alias));
        }
        
        // Remove duplicates
        for (List<String> aliases : REVERSE_MAPPING.values()) {
            Set<String> uniqueAliases = new LinkedHashSet<>(aliases);
            aliases.clear();
            aliases.addAll(uniqueAliases);
        }
    }
    
    private static String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    public static String mapOperator(String operator) {
        if (operator == null || operator.isEmpty()) {
            return operator;
        }
        
        String trimmed = operator.trim();
        String normalized = trimmed.toLowerCase();
        
        // Check case-insensitive mapping first
        if (CASE_INSENSITIVE_MAPPING.containsKey(normalized)) {
            return CASE_INSENSITIVE_MAPPING.get(normalized);
        }
        
        // Then check exact match
        return OPERATOR_MAPPING.getOrDefault(trimmed, trimmed);
    }
    
    /**
     * Get all possible operator names that could be stored in the database
     * for a given input operator (including the mapped standard name)
     */
    public static List<String> getAllPossibleNames(String mappedOperator) {
        List<String> possibleNames = new ArrayList<>();
        
        // Add the mapped operator itself
        possibleNames.add(mappedOperator);
        
        // Add all aliases that map to this standard name
        if (REVERSE_MAPPING.containsKey(mappedOperator)) {
            possibleNames.addAll(REVERSE_MAPPING.get(mappedOperator));
        }
        
        // Also check if the input might be an alias that maps to something else
        // and if so, include that standard name and its aliases
        for (Map.Entry<String, List<String>> entry : REVERSE_MAPPING.entrySet()) {
            if (entry.getValue().contains(mappedOperator.toLowerCase()) || 
                entry.getValue().contains(mappedOperator)) {
                possibleNames.add(entry.getKey());
                possibleNames.addAll(entry.getValue());
            }
        }
        
        // Remove duplicates and return
        return new ArrayList<>(new LinkedHashSet<>(possibleNames));
    }
    
    /**
     * Check if two operator names refer to the same operator
     */
    public static boolean isSameOperator(String operator1, String operator2) {
        String mapped1 = mapOperator(operator1);
        String mapped2 = mapOperator(operator2);
        return mapped1.equals(mapped2);
    }
}