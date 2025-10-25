import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Punto de entrada del programa
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        LinkedList<Object> lista = null;
        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Crear lista simplemente enlazada");
            System.out.println("2. Crear lista doblemente enlazada");
            System.out.println("3. Crear lista circular");
            System.out.println("4. Insertar elemento");
            System.out.println("5. Eliminar elemento");
            System.out.println("6. Buscar elemento");
            System.out.println("7. Mostrar lista");
            System.out.println("8. Ver ejemplos de tipos de datos");
            System.out.println("9. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Intenta de nuevo.");
                continue;
            }

            switch (opcion) {
                case 1:
                    lista = new LinkedList<>(false, false);
                    System.out.println("✅ Lista simplemente enlazada creada.");
                    break;
                case 2:
                    lista = new LinkedList<>(true, false);
                    System.out.println("✅ Lista doblemente enlazada creada.");
                    break;
                case 3:
                    lista = new LinkedList<>(false, true);
                    System.out.println("✅ Lista circular creada.");
                    break;
                case 4:
                    if (lista == null) {
                        System.out.println("⚠️ Primero debes crear una lista.");
                        break;
                    }
                    System.out.print("Ingresa el elemento: ");
                    String valor = br.readLine();
                    lista.insert(valor);
                    break;
                case 5:
                    if (lista == null) {
                        System.out.println("⚠️ Primero debes crear una lista.");
                        break;
                    }
                    System.out.print("Elemento a eliminar: ");
                    String valDel = br.readLine();
                    lista.delete(valDel);
                    break;
                case 6:
                    if (lista == null) {
                        System.out.println("⚠️ Primero debes crear una lista.");
                        break;
                    }
                    System.out.print("Elemento a buscar: ");
                    String valSearch = br.readLine();
                    boolean encontrado = lista.search(valSearch);
                    System.out.println(encontrado ? "🔍 Elemento encontrado." : "❌ Elemento no encontrado.");
                    break;
                case 7:
                    if (lista != null) lista.display();
                    else System.out.println("⚠️ Primero debes crear una lista.");
                    break;
                case 8:
                    System.out.println("\n--- EJEMPLOS DE TIPOS DE DATOS ---");
                    DataTypeExamples.showPrimitiveExamples();
                    DataTypeExamples.showStringExamples();
                    DataTypeExamples.showContactExamples();
                    break;
                case 9:
                    System.out.println("👋 Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }

        } while (opcion != 9);
    }
}
