// Clase LinkedList: gestiona las operaciones sobre la lista
public class LinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private boolean isCircular;
    private boolean isDoubly;

    public LinkedList(boolean isDoubly, boolean isCircular) {
        this.head = null;
        this.tail = null;
        this.isCircular = isCircular;
        this.isDoubly = isDoubly;
    }

    // Insertar un nuevo nodo al final
    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
            if (isCircular) tail.next = head;
        } else {
            tail.next = newNode;
            if (isDoubly) newNode.prev = tail;
            tail = newNode;
            if (isCircular) tail.next = head;
        }
        System.out.println("Elemento insertado: " + data);
    }

    // Para eliminar un nodo
    public void delete(T data) {
        if (head == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        Node<T> current = head;
        Node<T> previous = null;

        do {
            if (current.data.equals(data)) {
                if (previous == null) { // eliminar cabeza
                    head = head.next;
                    if (isCircular && tail != null) tail.next = head;
                } else {
                    previous.next = current.next;
                    if (isDoubly && current.next != null)
                        current.next.prev = previous;
                }

                if (current == tail) tail = previous;

                System.out.println("Elemento eliminado: " + data);
                return;
            }

            previous = current;
            current = current.next;
        } while (isCircular ? current != head : current != null);

        System.out.println("Elemento no encontrado.");
    }

    // Para buscar un nodo
    public boolean search(T data) {
        if (head == null) return false;

        Node<T> current = head;
        do {
            if (current.data.equals(data)) return true;
            current = current.next;
        } while (isCircular ? current != head : current != null);

        return false;
    }

    // Muestra todos los elementos de la lista
    public void display() {
        if (head == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        Node<T> current = head;
        System.out.print("Lista: ");
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (isCircular ? current != head : current != null);
        System.out.println();
    }
}