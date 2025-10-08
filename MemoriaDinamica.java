import java.util.ArrayList;

public class MemoriaDinamica {
    ArrayList<Integer> memoria = new ArrayList<>();
    int contador;

    public MemoriaDinamica() {
        contador = 0;
    }

    public void agregar(int valor) {
        memoria.add(valor);
        contador++;
    }

    public boolean eliminar() {
        if (contador > 0) {
            memoria.remove(--contador);
            return true;
        }
        return false;
    }

    public void mostrar() {
        System.out.print("[");
        for (int i = 0; i < contador; i++) {
            System.out.print(memoria.get(i));
            if (i < contador - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public int buscar(int valor) {
        for (int i = 0; i < contador; i++) {
            if (memoria.get(i) == valor) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        MemoriaDinamica memoria = new MemoriaDinamica();

        memoria.agregar(10);
        memoria.agregar(20);
        memoria.agregar(30);
        memoria.mostrar();

        memoria.agregar(50);
        memoria.agregar(20);
        memoria.agregar(10);
        memoria.agregar(340);
        memoria.mostrar();

        System.out.println(memoria.buscar(20));
        System.out.println(memoria.buscar(40));

        memoria.eliminar();
        memoria.mostrar();
    }
}
