public class Imprimir {

    // Método que imprime en pantalla el menú del conversor de moneda
    public String imprimirMenu(){
        String menu = """
                **************************************
                Bienvenid@ al Conversor de Monedas
                
                1) Dólar          (USD) =>> (ARS) Peso argentino
                2) Peso argentino (ARS) =>> (USD) Dólar
                3) Dólar          (USD) =>> (BRL) Real brasileño
                4) Real brasileño (BRL) =>> (USD) Dólar
                5) Dólar          (USD) =>> (COP) Peso colombiano
                6) Peso colombiano(COP) =>> (USD) Dólar
                7) Dólar          (USD) =>> (CLP) Peso chileno
                8) Peso chileno   (CLP) =>> (USD) Dólar
                9) Salir
                
                Elija una opción válida:
                ***************************************
                """;

        return menu;
    }

    // Método que imprime en pantalla el resultado de la conversión de moneda deseada por el usuario
    public String imprimirConversion(String base_code, String target_code, double monto){

        ConsultaExchangeRate consultaCambioMonedas = new ConsultaExchangeRate();

        Convertir conversion = consultaCambioMonedas.ConsultaExchangeRate(base_code,target_code,monto);

        String mensaje = "El monto de "+monto+" ["+base_code+"] corresponde al valor de "+
                        conversion.conversion_result()+" ["+target_code+"] a una tasa de cambio de "
                        + conversion.conversion_rate();

        return mensaje;
    }
}
