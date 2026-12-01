package com.smartprocure;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicación de consola para gestionar proveedores de SmartProcure (SENA).
 */
public class Main {

    private static final ProveedorDAO proveedorDao = new ProveedorDAO();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> crearProveedor(scanner);
                    case "2" -> listarProveedores();
                    case "3" -> buscarProveedorPorNit(scanner);
                    case "4" -> actualizarProveedor(scanner);
                    case "5" -> eliminarProveedor(scanner);
                    case "0" -> {
                        continuar = false;
                        System.out.println("Saliendo de SmartProcure...");
                    }
                    default -> System.out.println("Opción no válida. Intenta nuevamente.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SmartProcure - Gestión de Proveedores ===");
        System.out.println("1. Crear proveedor");
        System.out.println("2. Listar proveedores");
        System.out.println("3. Buscar proveedor por NIT");
        System.out.println("4. Actualizar proveedor");
        System.out.println("5. Eliminar proveedor");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opción: ");
    }

    private static void crearProveedor(Scanner scanner) {
        System.out.println("\n--- Nuevo Proveedor ---");
        String razonSocial = leerTextoObligatorio(scanner, "Razón social: ");
        String nit = leerTextoObligatorio(scanner, "NIT: ");
        String estado = leerTextoConDefecto(scanner, "Estado [ACTIVO]: ", "ACTIVO").toUpperCase();

        Proveedor nuevo = new Proveedor(razonSocial, nit, estado);
        try {
            if (proveedorDao.crear(nuevo)) {
                System.out.println("Proveedor creado con ID: " + nuevo.getId());
            } else {
                System.out.println("No fue posible registrar el proveedor.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: ya existe un proveedor con el NIT '" + nit + "'.");
        } catch (SQLException e) {
            imprimirErrorSql(e);
        }
    }

    private static void listarProveedores() {
        System.out.println("\n--- Lista de Proveedores ---");
        try {
            List<Proveedor> proveedores = proveedorDao.listar();
            if (proveedores.isEmpty()) {
                System.out.println("No hay proveedores registrados.");
                return;
            }
            System.out.printf("%-5s | %-40s | %-15s | %-10s%n", "ID", "RAZÓN SOCIAL", "NIT", "ESTADO");
            System.out.println("-".repeat(78));
            for (Proveedor proveedor : proveedores) {
                System.out.printf(
                        "%-5d | %-40s | %-15s | %-10s%n",
                        proveedor.getId(),
                        proveedor.getRazonSocial(),
                        proveedor.getNit(),
                        proveedor.getEstado()
                );
            }
        } catch (SQLException e) {
            imprimirErrorSql(e);
        }
    }

    private static void buscarProveedorPorNit(Scanner scanner) {
        System.out.println("\n--- Buscar Proveedor por NIT ---");
        String nit = leerTextoObligatorio(scanner, "NIT a buscar: ");
        try {
            Proveedor proveedor = proveedorDao.buscarPorNit(nit);
            if (proveedor == null) {
                System.out.println("No se encontró ningún proveedor con NIT: " + nit);
            } else {
                System.out.println("Encontrado: " + proveedor);
            }
        } catch (SQLException e) {
            imprimirErrorSql(e);
        }
    }

    private static void actualizarProveedor(Scanner scanner) {
        System.out.println("\n--- Actualizar Proveedor ---");
        String nitActual = leerTextoObligatorio(scanner, "NIT del proveedor a actualizar: ");
        try {
            Proveedor existente = proveedorDao.buscarPorNit(nitActual);
            if (existente == null) {
                System.out.println("No existe un proveedor con el NIT: " + nitActual);
                return;
            }

            System.out.println("Actual (ID " + existente.getId() + "): " + existente);
            System.out.println("Deja en blanco para conservar el valor actual.");

            String nuevaRazon = leerTextoConDefecto(
                    scanner,
                    "Nueva razón social [" + existente.getRazonSocial() + "]: ",
                    existente.getRazonSocial()
            );
            String nuevoNit = leerTextoConDefecto(
                    scanner,
                    "Nuevo NIT [" + existente.getNit() + "]: ",
                    existente.getNit()
            );
            String nuevoEstado = leerTextoConDefecto(
                    scanner,
                    "Nuevo estado [" + existente.getEstado() + "]: ",
                    existente.getEstado()
            ).toUpperCase();

            existente.setRazonSocial(nuevaRazon);
            existente.setNit(nuevoNit);
            existente.setEstado(nuevoEstado);

            if (proveedorDao.actualizar(existente)) {
                System.out.println("Proveedor actualizado correctamente.");
            } else {
                System.out.println("No se actualizó ningún registro.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: el nuevo NIT ya pertenece a otro proveedor.");
        } catch (SQLException e) {
            imprimirErrorSql(e);
        }
    }

    private static void eliminarProveedor(Scanner scanner) {
        System.out.println("\n--- Eliminar Proveedor ---");
        int id = leerEntero(scanner, "ID del proveedor a eliminar: ");
        try {
            if (proveedorDao.eliminar(id)) {
                System.out.println("Proveedor eliminado correctamente.");
            } else {
                System.out.println("No se encontró un proveedor con ID: " + id);
            }
        } catch (SQLException e) {
            imprimirErrorSql(e);
        }
    }

    private static String leerTextoObligatorio(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Este campo es obligatorio.");
        }
    }

    private static String leerTextoConDefecto(Scanner scanner, String mensaje, String valorPorDefecto) {
        System.out.print(mensaje);
        String valor = scanner.nextLine().trim();
        return valor.isEmpty() ? valorPorDefecto : valor;
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }

    private static void imprimirErrorSql(SQLException e) {
        System.out.println("Error de base de datos: " + e.getMessage());
        System.out.println("Verifica que MySQL de XAMPP esté activo y que la base 'smartprocure' exista.");
    }
}
