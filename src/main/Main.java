package main;

import dao.ClienteDAO;
import entities.Cliente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ClienteDAO dao = new ClienteDAO();

        int opcion;

        do {
            System.out.println("\n===== MINI CRM =====");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Eliminar cliente");
            System.out.println("4. Buscar cliente por ID");
            System.out.println("5. Actualizar cliente");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Telefono: ");
                    String telefono = scanner.nextLine();

                    System.out.print("Monto: ");
                    double monto = scanner.nextDouble();
                    scanner.nextLine();

                    Cliente nuevoCliente = new Cliente(nombre, telefono, monto);
                    dao.guardarCliente(nuevoCliente);
                    break;

                case 2:
                    dao.listarClientes();
                    break;

                case 3:
                    System.out.print("Ingrese el ID del cliente a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    scanner.nextLine();

                    dao.eliminarCliente(idEliminar);
                    break;

                case 4:
                    System.out.print("Ingrese el ID del cliente a buscar: ");
                    int idBuscar = scanner.nextInt();
                    scanner.nextLine();

                    Cliente clienteEncontrado = dao.buscarClientePorId(idBuscar);

                    if (clienteEncontrado != null) {
                        System.out.println("Cliente encontrado:");
                        System.out.println(clienteEncontrado);
                    } else {
                        System.out.println("No se encontró el cliente.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el ID del cliente a actualizar: ");
                    int idActualizar = scanner.nextInt();
                    scanner.nextLine();

                    Cliente clienteExistente = dao.buscarClientePorId(idActualizar);

                    if (clienteExistente != null) {
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = scanner.nextLine();

                        System.out.print("Nuevo telefono: ");
                        String nuevoTelefono = scanner.nextLine();

                        System.out.print("Nuevo monto: ");
                        double nuevoMonto = scanner.nextDouble();
                        scanner.nextLine();

                        Cliente clienteActualizado = new Cliente(idActualizar, nuevoNombre, nuevoTelefono, nuevoMonto);
                        dao.actualizarCliente(clienteActualizado);
                    } else {
                        System.out.println("No se encontró el cliente.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }

        } while (opcion != 6);

        scanner.close();
    }
}