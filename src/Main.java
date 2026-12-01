


void main() {

    Scanner scanner = new Scanner(System.in);
    boolean jugando = true;

    // TODO 2: Iniciar el bucle principal del juego (game loop)
    while (jugando) {

        // TODO 3: Leer el comando del usuario por teclado
        System.out.print("\n> ");
        //String comando = ...;

        String comando = scanner.nextLine();

            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */

        switch (comando) {
            case "ayuda" -> {
                System.out.println("Los comandos ejecutables son ");
                System.out.println("\"mirar\", \"inventario\", \"ir derecha\"");
                System.out.println("\"ir izquierda\", \"coger [objeto]\" ");
            }
            case "mirar" -> {
            }
            case "inventario" -> {
            }
            case "ir derecha" -> {
            }
            case "ir izquierda" -> {
            }
            case "coger" -> {
            }
            case "salir" -> {
                jugando = false;
            }
            default -> {
                System.out.println("Esa opcion no es valida mira los opciones validas con ayuda");
            }

        }

    }

    System.out.println("¡Gracias por jugar!");
    scanner.close();

}
