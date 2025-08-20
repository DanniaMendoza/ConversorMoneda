package com.conversor.services;

import com.conversor.models.Currency;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio para filtrar y gestionar monedas
 */
public class CurrencyFilterService {
    private final Map<String, String> currencyNames;

    public CurrencyFilterService() {
        this.currencyNames = initializeCurrencyNames();
    }

    /**
     * Inicializa un mapa con los nombres de las monedas más comunes
     */
    private Map<String, String> initializeCurrencyNames() {
        Map<String, String> currencies = new HashMap<>();
        
        // Monedas principales de América
        currencies.put("USD", "Dólar Estadounidense");
        currencies.put("CAD", "Dólar Canadiense");
        currencies.put("MXN", "Peso Mexicano");
        currencies.put("BRL", "Real Brasileño");
        currencies.put("ARS", "Peso Argentino");
        currencies.put("CLP", "Peso Chileno");
        currencies.put("COP", "Peso Colombiano");
        currencies.put("PEN", "Sol Peruano");
        currencies.put("UYU", "Peso Uruguayo");
        
        // Monedas principales de Europa
        currencies.put("EUR", "Euro");
        currencies.put("GBP", "Libra Esterlina");
        currencies.put("CHF", "Franco Suizo");
        currencies.put("SEK", "Corona Sueca");
        currencies.put("NOK", "Corona Noruega");
        currencies.put("DKK", "Corona Danesa");
        
        // Monedas principales de Asia
        currencies.put("JPY", "Yen Japonés");
        currencies.put("CNY", "Yuan Chino");
        currencies.put("KRW", "Won Surcoreano");
        currencies.put("INR", "Rupia India");
        currencies.put("SGD", "Dólar de Singapur");
        currencies.put("HKD", "Dólar de Hong Kong");
        
        // Otras monedas importantes
        currencies.put("AUD", "Dólar Australiano");
        currencies.put("NZD", "Dólar Neozelandés");
        currencies.put("ZAR", "Rand Sudafricano");
        currencies.put("RUB", "Rublo Ruso");
        
        return currencies;
    }

    /**
     * Obtiene las monedas más populares para mostrar al usuario
     */
    public List<Currency> getPopularCurrencies() {
        List<Currency> popularCurrencies = new ArrayList<>();
        
        String[] popularCodes = {"USD", "EUR", "GBP", "JPY", "CAD", "AUD", "CHF", "CNY", "MXN", "BRL"};
        
        for (String code : popularCodes) {
            String name = currencyNames.getOrDefault(code, "Moneda desconocida");
            popularCurrencies.add(new Currency(code, name));
        }
        
        return popularCurrencies;
    }

    /**
     * Obtiene las monedas de América Latina
     */
    public List<Currency> getLatinAmericanCurrencies() {
        List<Currency> latinCurrencies = new ArrayList<>();
        
        String[] latinCodes = {"MXN", "BRL", "ARS", "CLP", "COP", "PEN", "UYU"};
        
        for (String code : latinCodes) {
            String name = currencyNames.getOrDefault(code, "Moneda desconocida");
            latinCurrencies.add(new Currency(code, name));
        }
        
        return latinCurrencies;
    }

    /**
     * Busca monedas por código o nombre
     */
    public List<Currency> searchCurrencies(String searchTerm) {
        List<Currency> results = new ArrayList<>();
        String searchLower = searchTerm.toLowerCase();
        
        for (Map.Entry<String, String> entry : currencyNames.entrySet()) {
            String code = entry.getKey();
            String name = entry.getValue();
            
            if (code.toLowerCase().contains(searchLower) || 
                name.toLowerCase().contains(searchLower)) {
                results.add(new Currency(code, name));
            }
        }
        
        return results;
    }

    /**
     * Obtiene el nombre de una moneda por su código
     */
    public String getCurrencyName(String code) {
        return currencyNames.getOrDefault(code.toUpperCase(), "Moneda desconocida");
    }

    /**
     * Verifica si una moneda es válida
     */
    public boolean isValidCurrency(String code) {
        return currencyNames.containsKey(code.toUpperCase());
    }

    /**
     * Obtiene todas las monedas disponibles
     */
    public List<Currency> getAllCurrencies() {
        List<Currency> allCurrencies = new ArrayList<>();
        
        for (Map.Entry<String, String> entry : currencyNames.entrySet()) {
            allCurrencies.add(new Currency(entry.getKey(), entry.getValue()));
        }
        
        return allCurrencies;
    }
}
