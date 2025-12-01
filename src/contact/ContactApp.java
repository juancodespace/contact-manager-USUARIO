package contact;

import java.util.ArrayList;

public class ContactApp {

    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        if (contacts.isEmpty()) {
            System.out.println("No hay contactos cargados.");
        } else {
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
    }
}
