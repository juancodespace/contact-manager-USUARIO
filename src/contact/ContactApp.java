package contact;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class ContactApp {

    private static List<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        System.out.println("Contact Manager - Versión 0.2");
        System.out.println("Copyright 2025 – Todos los derechos reservados");
        Scanner sc = new Scanner(System.in);
        int option = 0;
        do {
            System.out.println("\n=== Contact Manager ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Guardar contactos en archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            option = Integer.parseInt(sc.nextLine());
            switch (option) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    listContacts();

                    break;
                case 3:
                    saveContacts();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (option != 0);
    }

    private static void addContact(Scanner sc) {
        System.out.print("Nombre: ");
        String name = sc.nextLine();

        System.out.print("Teléfono: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contacto agregado.");
    }

    private static void listContacts() {
        System.out.println("\n--- Lista de contactos ---");

        for (Contact c : contacts) {
            System.out.println(c);
        }

    }

    private static void saveContacts() {
        ContactStorage.saveToFile(contacts);
    }
}
