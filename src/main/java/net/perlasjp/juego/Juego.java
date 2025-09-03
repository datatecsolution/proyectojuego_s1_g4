public void iniciar() {

        Scanner scanner = new Scanner (System.in);
        combate =new Combate();
        Historia historia=new Historia();

        System.out.println("¡Bienvenido al juego de aventura!");
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        jugador = new Jugador(nombre);

        historia.introduccion();
        
        while (true) {
            System.out.printin("\n¿Qué deseas hacer?");
            System.out.println("1. Explorar");
            System.out.println("2. Ver estado");
            system.out.println("3. Salir");
            
            String opcion = scanner.nextline();

            switch (opcion) {
                case "1":
                    Enemigo enemigo = new Enemigo("Goblin", 20);
                    combate. iniciar(jugador, enemigo);
                    break;
                case "2":
                    jugador.mostrarEstado();

                    break;
                case "3":
                    System.out.println("¡Gracias por jugar!");
                    return;
                default:
                    System.out.printin("Opción no válida.");
            }
        
        }