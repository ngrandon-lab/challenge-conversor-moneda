# Conversor de Monedas Java 💱

Una aplicación de consola intuitiva y eficiente desarrollada en **Java** que permite realizar conversiones de divisas en tiempo real utilizando la API de **ExchangeRate-API**.
Proyecto desarrollado en el marco del Challenge 1 de Java del Programa ONE de Alura Latam.

## 🚀 Características

* **Conversión en tiempo real:** Obtiene las tasas de cambio actualizadas directamente desde una API externa.
* **Soporte multi-moneda:** Permite conversiones entre Dólar (USD), Peso Argentino (ARS), Real Brasileño (BRL), Peso Colombiano (COP) y Peso Chileno (CLP).
* **Interfaz amigable:** Menú interactivo por consola para una navegación fácil y clara.
* **Manejo de errores:** Validación de entradas de usuario para evitar cierres inesperados ante datos no numéricos.

## 🛠️ Tecnologías utilizadas

* **Java JDK 17+**: Utiliza características modernas como `records` y el nuevo `main` simplificado.
* **Gson (Google):** Para la conversión de datos JSON provenientes de la API a objetos Java.
* **HttpClient:** Para realizar las peticiones HTTP de forma nativa.
* **ExchangeRate-API:** Servicio externo para obtener los datos de divisas actualizados.

## 📦 Estructura del Proyecto

El proyecto está organizado en las siguientes clases:

| Clase | Descripción |
| :--- | :--- |
| `Principal.java` | Punto de entrada que gestiona el ciclo de vida de la aplicación y el menú. |
| `ConsultaExchangeRate.java` | Clase responsable de la lógica de conexión y consulta a la API. |
| `Convertir.java` | `Record` que actúa como DTO para mapear la respuesta JSON de la API. |
| `Imprimir.java` | Clase dedicada a la visualización del menú y el formato de los resultados. |

## ⚙️ Configuración e Instalación

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/tu-usuario/nombre-del-repo.git](https://github.com/tu-usuario/nombre-del-repo.git)
   
2. **Obtener una API Key:**
Debes registrarte en ExchangeRate-API para obtener tu propia llave de acceso.

3. **Configurar la API Key:**
En el archivo ConsultaExchangeRate.java, asegúrate de colocar tu llave en la variable api_key:

* **String api_key = "TU_API_KEY_AQUÍ";**

4. **Dependencias:**
Este proyecto requiere la librería Gson. Asegúrate de incluirla en tu proyecto (vía Maven, Gradle o añadiendo el JAR manualmente).

## 🖥️ Ejemplo de Interfaz
Al ejecutar la aplicación, podrás interactuar con el siguiente menú:

**************************************
Bienvenid@ al Conversor de Monedas

1) Dólar          (USD) =>> (ARS) Peso argentino
2) Peso argentino (ARS) =>> (USD) Dólar
   ...
9) Salir
***************************************
