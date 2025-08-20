# 🌎 Conversor de Monedas

Un conversor de monedas desarrollado en Java que utiliza la API de ExchangeRate-API para obtener tasas de cambio en tiempo real.

## 📋 Características

- ✅ Conversión entre múltiples monedas
- ✅ Tasas de cambio en tiempo real
- ✅ Interfaz de usuario amigable en consola
- ✅ Filtrado de monedas populares
- ✅ Búsqueda de monedas por código o nombre
- ✅ Soporte para monedas de América Latina
- ✅ Manejo de errores robusto

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Maven** - Gestión de dependencias
- **Gson** - Procesamiento de JSON
- **OkHttp** - Cliente HTTP para API calls
- **ExchangeRate-API** - Fuente de datos de tasas de cambio

## 📦 Estructura del Proyecto

```
src/
└── main/
    └── java/
        └── com/
            └── conversor/
                ├── ConversorMoneda.java          # Clase principal
                ├── models/
                │   ├── Currency.java             # Modelo de moneda
                │   ├── ConversionResult.java     # Resultado de conversión
                │   └── ExchangeRateResponse.java # Respuesta de API
                └── services/
                    ├── ExchangeRateService.java  # Servicio de API
                    └── CurrencyFilterService.java # Filtrado de monedas
```

## 🚀 Instalación y Configuración

### Prerrequisitos

- Java 17 o superior
- Maven 3.6 o superior
- Conexión a internet

### Pasos de Instalación

1. **Clona el repositorio**
   ```bash
   git clone https://github.com/tu-usuario/ConversorMoneda.git
   cd ConversorMoneda
   ```

2. **Obtén tu API Key**
   - Ve a [ExchangeRate-API](https://www.exchangerate-api.com/)
   - Regístrate para obtener una clave gratuita
   - Copia tu API key

3. **Configura la API Key**
   - Abre `src/main/java/com/conversor/ConversorMoneda.java`
   - Reemplaza `"YOUR_API_KEY"` con tu clave real:
   ```java
   String apiKey = "tu-api-key-aqui";
   ```

4. **Compila el proyecto**
   ```bash
   mvn clean compile
   ```

5. **Ejecuta la aplicación**
   ```bash
   mvn exec:java -Dexec.mainClass="com.conversor.ConversorMoneda"
   ```

## 💡 Uso de la Aplicación

### Menú Principal

La aplicación presenta un menú interactivo con las siguientes opciones:

1. **💱 Convertir monedas** - Realiza conversiones entre diferentes monedas
2. **⭐ Ver monedas populares** - Muestra las monedas más utilizadas
3. **🌎 Ver monedas de América Latina** - Lista monedas latinoamericanas
4. **🔍 Buscar moneda** - Busca monedas por código o nombre
5. **📜 Ver todas las monedas disponibles** - Lista completa de monedas
6. **🚪 Salir** - Cierra la aplicación

### Ejemplo de Conversión

```
💱 CONVERSIÓN DE MONEDAS
------------------------------
Ingresa el código de la moneda origen (ej: USD, EUR): USD
Ingresa el código de la moneda destino (ej: MXN, BRL): EUR
Ingresa la cantidad a convertir: 100

🔄 Consultando tasas de cambio...

============================================================
✅ RESULTADO DE LA CONVERSIÓN
============================================================
💰 Cantidad original: 100.00 USD (Dólar Estadounidense)
💸 Cantidad convertida: 92.15 EUR (Euro)
📊 Tasa de cambio: 1 USD = 0.9215 EUR
============================================================
```

## 🌍 Monedas Soportadas

### Monedas Populares
- USD - Dólar Estadounidense
- EUR - Euro
- GBP - Libra Esterlina
- JPY - Yen Japonés
- CAD - Dólar Canadiense
- AUD - Dólar Australiano
- CHF - Franco Suizo
- CNY - Yuan Chino
- MXN - Peso Mexicano
- BRL - Real Brasileño

### Monedas de América Latina
- MXN - Peso Mexicano
- BRL - Real Brasileño
- ARS - Peso Argentino
- CLP - Peso Chileno
- COP - Peso Colombiano
- PEN - Sol Peruano
- UYU - Peso Uruguayo

## 🔧 Configuración Avanzada

### Variables de Entorno

Puedes configurar la API key usando variables de entorno:

```java
String apiKey = System.getenv("EXCHANGE_API_KEY");
if (apiKey == null || apiKey.isEmpty()) {
    apiKey = "YOUR_API_KEY"; // Fallback
}
```

### Personalización de Monedas

Para agregar más monedas, edita el método `initializeCurrencyNames()` en `CurrencyFilterService.java`:

```java
currencies.put("NOK", "Corona Noruega");
currencies.put("SEK", "Corona Sueca");
// Agrega más monedas aquí
```

## 🧪 Pruebas

Para ejecutar las pruebas (cuando estén implementadas):

```bash
mvn test
```

## 📝 Logs y Debugging

La aplicación incluye manejo de errores para:
- Conexiones de red fallidas
- Monedas no válidas
- Entradas de usuario incorrectas
- Errores de la API

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para contribuir:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/nueva-caracteristica`)
3. Commit tus cambios (`git commit -m 'Agrega nueva característica'`)
4. Push a la rama (`git push origin feature/nueva-caracteristica`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 👨‍💻 Autor

Desarrollado como parte del desafío de programación de Alura ORACLE.

## 🙏 Agradecimientos

- [ExchangeRate-API](https://www.exchangerate-api.com/) por proporcionar las tasas de cambio
- [Alura](https://www.alura.com.br/) por el desafío de programación
- [Oracle](https://www.oracle.com/) por el programa ONE

## 📞 Soporte

Si tienes alguna pregunta o problema, puedes:
- Abrir un issue en GitHub
- Consultar la documentación de la API en [ExchangeRate-API Docs](https://www.exchangerate-api.com/docs)

---

¡Disfruta convirtiendo monedas! 🚀💰
