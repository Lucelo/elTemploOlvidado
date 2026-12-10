import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */

public class BaseDeProyecto {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "Te encuentras dentro de un templo en las catacumbas del antiguo Egipto. Eres investigador de reliquias preciosas antiguas y accediste al templo con la idea de buscar nuevos tesoros. " +
            "Pero algo pasó. Tras entrar al templo escuchaste como la puerta de piedra se cerraba. Ahora te encuentras encerrado en un templo incomunicado y sin salida , la única manera es avanzar y tratar de buscar otra salida." +
            "¿Cómo es posible que se haya cerrado sola la puerta?";
    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {


            //habitación0
            "El Pasadizo:  Estás en una habitación que tienes que atravesar con cuidado. Debes pisar las baldosas correctas para evitar las trampas. " +
                    "Si alguna trampa es activada deberás acostarte en el suelo rapidamente para evitarla. Deberás volver a intentarlo ",

            //habitación1
            "La bendición del faraón: Te encuentras en la habitaciñon del faraón. EL faraón posee un bastón de 4 símbolos, cuyo extremo puede girarse." +
                    "Los símbolos son El Escarabajo, El Ojo de Horus,El Sol y El halcón.Los símbolos deben colocarse siguiendo el orden correcto que indica la luz del sol proyectada en el suelo",
            //habibtación2
            "La cámara de la avaricia: El faraón te plantea una tú ultima prueba . El jugador llega a una cámara llena de oro, joyas y riquezas. En el centro encuentra una balanza de la codicia." +
                    " puedes coger todos los tesoros que quieras, pero únicamente podrás salir si depositas un solo tesoro en la balanza."
    };


    // Los objetos que hay en cada habitación.
// TODO: (Skin) Rellenad esto con vuestros objetos
// Objetos del juego
    private static String llave = "llave";
    private static String tesoro = "tesoro";

    private static String[][] objetosMapa = {
            {"trampas", null},           // Objetos en Habitación 0
            {"baston", llave},           // Objetos en Habitación 1
            {tesoro, "balanza"},      // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];


    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

// --- FIN DE LA DEFINICIÓN DE DATOS ---

    public static boolean almacenarInventario(String nombreObjetos) {


        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] == null) {            //Si una de las casillas está vacía
                inventario[i] = nombreObjetos; //Le asignamos ese nombre en el caso de que haya esoacio en el inventario.
                return true;
            }
        }

        System.out.println("El inventario ya está lleno");
        return false;
    }

    public static void cogerObjetos(String nombreObjetos) {

        boolean encontrado = false;

        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {//Recorremos los objetos en la habitación actual
            if (nombreObjetos.equals(objetosMapa[habitacionActual][i])) {
                if (almacenarInventario(nombreObjetos)) {
                    objetosMapa[habitacionActual][i] = null;
                    encontrado = true;
                    break;
                }


            }

        }
        if (!encontrado) {
            System.out.println("No se puede coger");

        }

    }

    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;


        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");


        // TODO 1a: Muestra la descripción general del juego
        System.out.println(descripcionJuego);
        // TODO 1b: Muestra la descripción de la primera habitación
        // Pista: System.out.println(habitaciones[...]);
        System.out.println(habitaciones[habitacionActual]);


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
                    System.out.println("\"mirar\", \"inventario\", \"avanzar\"");
                    System.out.println("\"retroceder\", \"coger [objeto]\", \"salir\" ");
                }
                case "mirar" -> {

                    System.out.println(habitaciones[habitacionActual]);

                }
                case "inventario" -> {
                    almacenarInventario("llave");
                    almacenarInventario("tesoro");
                }
                case "avanzar" -> {
                    if (habitacionActual < habitaciones.length - 1) {
                        habitacionActual++;
                        System.out.println("Avanzas a la siguiente habitacion");
                    } else {
                        System.out.println("No se puede avanzar");
                    }

                }
                case "retroceder" -> {
                    if (habitacionActual > 0) {
                        habitacionActual--;
                        System.out.println("Retrocedes a la habitación anterior.");
                    } else {
                        System.out.println("No se puede retroceder");
                    }

                }
                case "coger" -> {
                    System.out.println("¿Qué objeto quieres coger?");
                    String objetoACoger = scanner.nextLine();
                    cogerObjetos(objetoACoger);
                    //cogerObjetos("tesoro");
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

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */


}

