package com.conversor.services;

import com.conversor.models.ExchangeRateResponse;
import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

/**
 * Servicio para consumir la API de Exchange Rate
 */
public class ExchangeRateService {
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    private final String apiKey;
    private final OkHttpClient client;
    private final Gson gson;

    public ExchangeRateService(String apiKey) {
        this.apiKey = apiKey;
        this.client = new OkHttpClient();
        this.gson = new Gson();
    }

    /**
     * Obtiene las tasas de cambio para una moneda base
     * @param baseCurrency Código de la moneda base (ej: USD, EUR)
     * @return Respuesta con las tasas de cambio
     * @throws IOException Si hay error en la petición HTTP
     */
    public ExchangeRateResponse getExchangeRates(String baseCurrency) throws IOException {
        String url = BASE_URL + apiKey + "/latest/" + baseCurrency;
        
        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Error en la petición: " + response);
            }

            String jsonResponse = response.body().string();
            return gson.fromJson(jsonResponse, ExchangeRateResponse.class);
        }
    }

    /**
     * Convierte una cantidad de una moneda a otra
     * @param fromCurrency Moneda origen
     * @param toCurrency Moneda destino
     * @param amount Cantidad a convertir
     * @return Cantidad convertida
     * @throws IOException Si hay error en la petición HTTP
     */
    public double convertCurrency(String fromCurrency, String toCurrency, double amount) throws IOException {
        ExchangeRateResponse response = getExchangeRates(fromCurrency);
        
        if (response.getConversion_rates().containsKey(toCurrency)) {
            double rate = response.getConversion_rates().get(toCurrency);
            return amount * rate;
        } else {
            throw new IllegalArgumentException("Moneda no encontrada: " + toCurrency);
        }
    }

    /**
     * Obtiene la tasa de cambio entre dos monedas
     * @param fromCurrency Moneda origen
     * @param toCurrency Moneda destino
     * @return Tasa de cambio
     * @throws IOException Si hay error en la petición HTTP
     */
    public double getExchangeRate(String fromCurrency, String toCurrency) throws IOException {
        ExchangeRateResponse response = getExchangeRates(fromCurrency);
        
        if (response.getConversion_rates().containsKey(toCurrency)) {
            return response.getConversion_rates().get(toCurrency);
        } else {
            throw new IllegalArgumentException("Moneda no encontrada: " + toCurrency);
        }
    }
}
