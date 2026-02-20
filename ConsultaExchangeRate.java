import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaExchangeRate {

    // Configurar su API_KEY personal del servicio ExchangeRate-API
    String api_key = " ";

    // Método que realiza la consulta del tipo de cambio en el servicio API de ExchangeRate
    public Convertir ConsultaExchangeRate(String base_code, String target_code, double monto) {

        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/"+api_key+"/pair/"+base_code+"/"+target_code+"/"+monto);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Convertir.class);

        } catch (Exception e) {
            throw new RuntimeException("No se logró realizar la conversión: "+base_code+" =>> "+target_code);
        }

    }

}
