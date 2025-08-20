package com.conversor;

import com.conversor.models.ConversionResult;
import com.conversor.models.Currency;
import com.conversor.services.CurrencyFilterService;
import com.conversor.services.ExchangeRateService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal del Conversor de Monedas
 */
public class ConversorMoneda {
    private final ExchangeRateService exchangeService;
    private final CurrencyFilterService filterService;
    private final Scanner scanner;

    public ConversorMoneda(String apiKey) {
        this.exchangeService = new ExchangeRateService(apiKey);
        this.filterService = new CurrencyFilterService();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║        🌎 CONVERSOR DE MONEDAS 🌎        ║");
        System.out.println("║              ¡Bienvenido!               ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        boolean continuar = true;
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    realizarConversion();
                    break;
                case 2:
                    mostrarMonedasPopulares();
                    break;
                case 3:
                    mostrarMonedasLatinas();
                    break;
                case 4:
                    buscarMoneda();
                    break;
                case 5:
                    mostrarTodasLasMonedas();
                    break;
                case 6:
                    System.out.println("¡Gracias por usar el Conversor de Monedas! 👋");
                    continuar = false;
                    break;
                default:
                    System.out.println("❌ Opción no válida. Por favor, selecciona una opción del 1 al 6.");
            }

            if (continuar) {
                System.out.println("\nPresiona Enter para continuar...");
                scanner.nextLine();
            }
        }
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📋 MENÚ PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. 💱 Convertir monedas");
        System.out.println("2. ⭐ Ver monedas populares");
        System.out.println("3. 🌎 Ver monedas de América Latina");
        System.out.println("4. 🔍 Buscar moneda");
        System.out.println("5. 📜 Ver todas las monedas disponibles");
        System.out.println("6. 🚪 Salir");
        System.out.println("=".repeat(50));
        System.out.print("Selecciona una opción: ");
    }

    private int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void realizarConversion() {
        System.out.println("\n💱 CONVERSIÓN DE MONEDAS");
        System.out.println("-".repeat(30));

        try {
            // Leer moneda origen
            System.out.print("Ingresa el código de la moneda origen (ej: USD, EUR): ");
            String fromCurrency = scanner.nextLine().toUpperCase().trim();

            if (!filterService.isValidCurrency(fromCurrency)) {
                System.out.println("❌ Moneda origen no válida: " + fromCurrency);
                return;
            }

            // Leer moneda destino
            System.out.print("Ingresa el código de la moneda destino (ej: MXN, BRL): ");
            String toCurrency = scanner.nextLine().toUpperCase().trim();

            if (!filterService.isValidCurrency(toCurrency)) {
                System.out.println("❌ Moneda destino no válida: " + toCurrency);
                return;
            }

            // Leer cantidad
            System.out.print("Ingresa la cantidad a convertir: ");
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("❌ La cantidad debe ser mayor a 0");
                return;
            }

            // Realizar conversión
            System.out.println("\n🔄 Consultando tasas de cambio...");
            
            double convertedAmount = exchangeService.convertCurrency(fromCurrency, toCurrency, amount);
            double exchangeRate = exchangeService.getExchangeRate(fromCurrency, toCurrency);
            
            ConversionResult result = new ConversionResult(fromCurrency, toCurrency, amount, convertedAmount, exchangeRate);
            
            // Mostrar resultado
            mostrarResultadoConversion(result);

        } catch (NumberFormatException e) {
            System.out.println("❌ Por favor, ingresa un número válido");
        } catch (IOException e) {
            System.out.println("❌ Error al consultar la API: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error inesperado: " + e.getMessage());
        }
    }

    private void mostrarResultadoConversion(ConversionResult result) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ RESULTADO DE LA CONVERSIÓN");
        System.out.println("=".repeat(60));
        
        String fromName = filterService.getCurrencyName(result.getFromCurrency());
        String toName = filterService.getCurrencyName(result.getToCurrency());
        
        System.out.printf("💰 Cantidad original: %.2f %s (%s)%n", 
                result.getAmount(), result.getFromCurrency(), fromName);
        System.out.printf("💸 Cantidad convertida: %.2f %s (%s)%n", 
                result.getConvertedAmount(), result.getToCurrency(), toName);
        System.out.printf("📊 Tasa de cambio: 1 %s = %.4f %s%n", 
                result.getFromCurrency(), result.getExchangeRate(), result.getToCurrency());
        System.out.println("=".repeat(60));
    }

    private void mostrarMonedasPopulares() {
        System.out.println("\n⭐ MONEDAS POPULARES");
        System.out.println("-".repeat(40));
        
        List<Currency> popularCurrencies = filterService.getPopularCurrencies();
        mostrarListaMonedas(popularCurrencies);
    }

    private void mostrarMonedasLatinas() {
        System.out.println("\n🌎 MONEDAS DE AMÉRICA LATINA");
        System.out.println("-".repeat(40));
        
        List<Currency> latinCurrencies = filterService.getLatinAmericanCurrencies();
        mostrarListaMonedas(latinCurrencies);
    }

    private void buscarMoneda() {
        System.out.println("\n🔍 BUSCAR MONEDA");
        System.out.println("-".repeat(25));
        System.out.print("Ingresa el código o nombre de la moneda: ");
        String searchTerm = scanner.nextLine().trim();

        if (searchTerm.isEmpty()) {
            System.out.println("❌ Por favor, ingresa un término de búsqueda");
            return;
        }

        List<Currency> results = filterService.searchCurrencies(searchTerm);
        
        if (results.isEmpty()) {
            System.out.println("❌ No se encontraron monedas que coincidan con: " + searchTerm);
        } else {
            System.out.println("\n📋 Resultados de la búsqueda:");
            mostrarListaMonedas(results);
        }
    }

    private void mostrarTodasLasMonedas() {
        System.out.println("\n📜 TODAS LAS MONEDAS DISPONIBLES");
        System.out.println("-".repeat(50));
        
        List<Currency> allCurrencies = filterService.getAllCurrencies();
        mostrarListaMonedas(allCurrencies);
    }

    private void mostrarListaMonedas(List<Currency> currencies) {
        if (currencies.isEmpty()) {
            System.out.println("No hay monedas para mostrar.");
            return;
        }

        for (int i = 0; i < currencies.size(); i++) {
            Currency currency = currencies.get(i);
            System.out.printf("%2d. %s%n", i + 1, currency);
        }
    }

    public static void main(String[] args) {
        // IMPORTANTE: Reemplaza "YOUR_API_KEY" con tu clave real de ExchangeRate-API
        // Puedes obtener una clave gratuita en: https://www.exchangerate-api.com/
        String apiKey = "YOUR_API_KEY";
        
        if ("YOUR_API_KEY".equals(apiKey)) {
            System.out.println("⚠️  ADVERTENCIA: Necesitas configurar tu API key!");
            System.out.println("📝 Obtén una clave gratuita en: https://www.exchangerate-api.com/");
            System.out.println("🔧 Reemplaza 'YOUR_API_KEY' en el código con tu clave real");
            System.out.println("\n💡 Para pruebas, el programa continuará pero puede no funcionar correctamente...");
            System.out.println();
        }

        ConversorMoneda conversor = new ConversorMoneda(apiKey);
        conversor.iniciar();
    }
}
