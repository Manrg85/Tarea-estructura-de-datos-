// Clase DataTypeExamples: demuestra el uso de diferentes tipos de datos en listas
public class DataTypeExamples {

    // Un ejemplo con tipo de dato primitivo
    public static void showPrimitiveExamples() {
        LinkedList<Integer> intList = new LinkedList<>(false, false);
        intList.insert(10);
        intList.insert(20);
        intList.insert(30);
        System.out.println("Ejemplo con enteros:");
        intList.display();
    }

    // Un ejemplo con tipo de dato complejo
    public static void showStringExamples() {
        LinkedList<String> strList = new LinkedList<>(true, false);
        strList.insert("Hola");
        strList.insert("Estructuras");
        strList.insert("de Datos");
        System.out.println("Ejemplo con Strings (lista doblemente enlazada):");
        strList.display();
    }

    // Un ejemplo con tipo de dato abstracto
    public static void showContactExamples() {
        LinkedList<Contact> contactList = new LinkedList<>(false, true);
        contactList.insert(new Contact("Juan", "Calle 123", "555-1234"));
        contactList.insert(new Contact("Ana", "Avenida 45", "555-6789"));
        contactList.insert(new Contact("Luis", "Boulevard 9", "555-0001"));
        System.out.println("Ejemplo con contactos (lista circular):");
        contactList.display();
    }
}

// Clase Contact representa un contacto con nombre, dirección y teléfono
class Contact {
    String nombre;
    String direccion;
    String telefono;

    public Contact(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}