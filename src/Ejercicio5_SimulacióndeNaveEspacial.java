public class Ejercicio5_SimulacióndeNaveEspacial {

    static class NaveEspacial {
        String nombre;
        int combustible;
        int capacidadMaxima = 100;

        NaveEspacial(String nombre, int combustible) {
            this.nombre = nombre;
            this.combustible = combustible;
        }

        void avanzar(int distancia) {
            int consumo = distancia; // 1 unidad de combustible por unidad de distancia
            if (combustible >= consumo) {
                combustible -= consumo;
                System.out.println(nombre + " avanzó " + distancia + " unidades.");
            } else {
                System.out.println("No hay suficiente combustible para avanzar " + distancia + " unidades.");
            }
        }

        void recargarCombustible(int cantidad) {
            if (combustible + cantidad <= capacidadMaxima) {
                combustible += cantidad;
                System.out.println("Se recargaron " + cantidad + " unidades de combustible.");
            } else {
                combustible = capacidadMaxima;
                System.out.println("Tanque lleno. No se puede superar la capacidad máxima.");
            }
        }

        void mostrarEstado() {
            System.out.println("Nave: " + nombre);
            System.out.println("Combustible actual: " + combustible + " unidades");
            System.out.println("-----------------------------");
        }
    }

    public static void main(String[] args) {
        NaveEspacial nave1 = new NaveEspacial("Explorer-1", 50);

        nave1.mostrarEstado();

        nave1.avanzar(60); // No alcanza
        nave1.recargarCombustible(40); // Recarga
        nave1.avanzar(60); // Ahora sí puede

        nave1.mostrarEstado();
    }
}
