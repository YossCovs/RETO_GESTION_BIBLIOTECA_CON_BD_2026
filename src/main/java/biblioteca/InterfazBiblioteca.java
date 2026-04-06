/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;
import java.util.Scanner;

/**
 *
 * @author Solecito
 */
public class InterfazBiblioteca {
      private Controlador controlador;
    private Scanner sc;

    public InterfazBiblioteca() {
        Biblioteca biblioteca = new Biblioteca();
        controlador = new Controlador(biblioteca);
        sc = new Scanner(System.in);
    }

    public void mostrar() {

        int opcion;

        do {
            System.out.println("\n--- BIBLIOTECA ---");
            System.out.println("1. Agregar");
            System.out.println("2. Eliminar");
            System.out.println("3. Listar");
            System.out.println("4. Buscar");
            System.out.println("5. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Titulo: ");
                    String t = sc.nextLine();
                    System.out.print("Autor: ");
                    String a = sc.nextLine();
                    controlador.manejarAgregar(t, a);
                    break;

                case 2:
                    System.out.print("Titulo: ");
                    controlador.manejarEliminar(sc.nextLine());
                    break;

                case 3:
                    System.out.println(controlador.manejarListar());
                    break;

                case 4:
                    System.out.print("Titulo: ");
                    boolean existe = controlador.manejarBuscar(sc.nextLine());
                    System.out.println(existe ? "Sí existe" : "No existe");
                    break;
            }

        } while (opcion != 5);
    }
}
