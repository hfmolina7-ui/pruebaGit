package Git;

import java.util.Scanner;
import java.time.LocalDate;

public class SorteoSecreto {
    static String[] participantes;
    public static void consultarParticipantes(String[] participantes) {

    if (participantes == null || participantes.length == 0) {
        System.out.println("No hay participantes registrados.");
        return;
    }

    System.out.println("Lista de participantes registrados:");

    for (int i = 0; i < participantes.length; i++) {
        System.out.println((i + 1) + ". " + participantes[i]);
    }
}
    public static void RegistroInformacionParticipante(String rol_login, Scanner sc) {

    System.out.println("Para continuar con la creación del sorteo, ingrese el número de participantes:");
    int total_participantes = sc.nextInt();
    sc.nextLine();

    participantes = new String[total_participantes];

    System.out.println("A continuación, ingrese el nombre de cada participante:");

    for (int i = 0; i < participantes.length; i++) {

        boolean exists;

        do {
            exists = false;

            System.out.println("Ingresa el nombre del participante " + (i + 1) + ":");
            String newName = sc.nextLine().trim();

            
            for (int j = 0; j < i; j++) {
                if (participantes[j].equalsIgnoreCase(newName)) {
                    exists = true;
                    System.out.println("El nombre ya existe. Intente nuevamente.");
                    break;
                }
            }

            if (!exists) {
                participantes[i] = newName;
                System.out.println("Nombre válido, se puede registrar.");
            }

        } while (exists);
    }

    System.out.println("Todos los participantes fueron registrados correctamente.");

        } 

    


    public static void rol_usuario(String rol_login, Scanner sc) {

        System.out.println("--- Bienvenido Administrador ---");
        System.out.println("Ha iniciado la configuración de un sorteo");

        System.out.println("¿Cómo desea llamar este sorteo?");
        String nombre_sorteo = sc.nextLine();
        System.out.println("Nombre del sorteo: " + nombre_sorteo);

        System.out.println("Añade una descripción al sorteo");
        String descripcion = sc.nextLine();
        System.out.println("Descripción del sorteo: " + descripcion);
       
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 

        System.out.println("--- Bienvenido al programa ---");
        System.out.println("-- Sorteo Secreto --");
        System.out.println("Elige un rol de juego");
        System.out.println("Administrador");
        System.out.println("Participante");

        String rol_login = sc.nextLine();

        if (rol_login.equals("Administrador")) {
            rol_usuario(rol_login, sc); 
            LocalDate now = LocalDate.now();
            System.out.println("Fecha de creación del sistema: "+now);
            String estado = "Creado";
            System.out.println("Estado del sorteo: "+estado);
            RegistroInformacionParticipante(rol_login, sc);
            consultarParticipantes(participantes);
          
            

        }

    }
}




    
