public class Ejercicio4_GestióndeGallinasenGranjaDigital {

    static class Gallina {
        int idGallina;
        int edad;
        int huevosPuestos;

        Gallina(int idGallina, int edad, int huevosPuestos) {
            this.idGallina = idGallina;
            this.edad = edad;
            this.huevosPuestos = huevosPuestos;
        }

        void ponerHuevo() {
            huevosPuestos += 1;
        }

        void envejecer() {
            edad += 1;
        }

        void mostrarEstado() {
            System.out.println("ID Gallina: " + idGallina);
            System.out.println("Edad: " + edad + " años");
            System.out.println("Huevos puestos: " + huevosPuestos);
            System.out.println("-----------------------------");
        }
    }

    public static void main(String[] args) {
        Gallina gallina1 = new Gallina(1, 2, 10);
        Gallina gallina2 = new Gallina(2, 1, 5);

        gallina1.mostrarEstado();
        gallina2.mostrarEstado();

        // Simular acciones
        gallina1.envejecer();
        gallina1.ponerHuevo();

        gallina2.envejecer();
        gallina2.ponerHuevo();
        gallina2.ponerHuevo();

        // Mostrar estado final
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }
}
