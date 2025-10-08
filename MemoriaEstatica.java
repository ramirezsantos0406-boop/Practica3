public class MemoriaEstatica {
    private final int[] memoria;
    private int contador;

    public MemoriaEstatica(int tamano) {
        memoria = new int[tamano];
        contador = 0;
    }

    public boolean agregar(int valor) {
        if (contador < memoria.length) {
            memoria[contador] = valor;
            contador++;
            return true;
        }
        return false;
    }

    public void mostrar() {
        System.out.print("Memoria: [ ");
        for (int i = 0; i < contador; i++) {
            System.out.print(memoria[i] + " ");
        }
        System.out.println("]");
    }

    public int buscar(int valor) {
        for (int i = 0; i < contador; i++) {
            if (memoria[i] == valor) {
                return i;
            }
        }
        return -1; // No encontrado
    }

    public boolean eliminar() {
        if (contador > 0) {
            contador--;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        MemoriaEstatica memoria = new MemoriaEstatica(5);

        memoria.agregar(10);
        memoria.agregar(20);
        memoria.agregar(30);

        memoria.mostrar();

        System.out.println("Índice de 20: " + memoria.buscar(20));
        System.out.println("Índice de 40: " + memoria.buscar(40));

        memoria.eliminar();
        memoria.mostrar();
    }
}