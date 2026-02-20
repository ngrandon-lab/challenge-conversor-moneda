void main() {

    // Inicializamos clases y variables de la aplicación
    Scanner teclado = new Scanner(System.in);
    Imprimir imprimir = new Imprimir();
    Imprimir conversion = new Imprimir();

    int opcionUsuario = 0;
    double montoConvertir = 0.0;

    // Opción que imprime el menu hasta que el usuario ingrese 9 para Salir
    while (opcionUsuario != 9) {
        try {
            IO.println(imprimir.imprimirMenu());
            opcionUsuario = teclado.nextInt();

            // Validamos la opción del usuario para solicitar la cantidad que desea convertir
            if (0 < opcionUsuario && opcionUsuario < 9) {
                IO.println("Ingrese la cantidad que desea convetir");
                montoConvertir = teclado.nextDouble();
            }

            // Determinamos la opción de conversión del usuario y se llama la clase Convetir
            switch (opcionUsuario) {
                case 1: // USD --> ARS
                    IO.println(conversion.imprimirConversion("USD", "ARS", montoConvertir));
                    break;
                case 2: // ARS --> USD
                    IO.println(conversion.imprimirConversion("ARS", "USD", montoConvertir));
                    break;
                case 3: // USD --> BRL
                    IO.println(conversion.imprimirConversion("USD", "BRL", montoConvertir));
                    break;
                case 4: // BRL --> USD
                    IO.println(conversion.imprimirConversion("BRL", "USD", montoConvertir));
                    break;
                case 5: // USD --> COP
                    IO.println(conversion.imprimirConversion("USD", "COP", montoConvertir));
                    break;
                case 6: // COP --> USD
                    IO.println(conversion.imprimirConversion("COP", "USD", montoConvertir));
                    break;
                case 7: // USD --> CLP
                    IO.println(conversion.imprimirConversion("USD", "CLP", montoConvertir));
                    break;
                case 8: // CLP --> USD
                    IO.println(conversion.imprimirConversion("CLP", "USD", montoConvertir));
                    break;
                case 9:
                    // Mensaje de salida del servicio de Conversor de Moneda
                    IO.println("Gracias por utilizar nuestro servicio!");
                    break;
                default:
                    IO.println("Opción inválida");
            }
        } catch (Exception e) {
            IO.println(e.getMessage());
            IO.println("Error, se aceptan solo números");
        }

    }
}

