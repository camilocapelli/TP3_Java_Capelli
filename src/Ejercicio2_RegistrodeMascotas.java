public class Ejercicio2_RegistroDeMascotas {

    static class Mascota {
        String nombre;
        String especie;
        int edad;

        Mascota(String nombre, String especie, int edad) {
            this.nombre = nombre;
            this.especie = especie;
            this.edad = edad;
        }

        void mostrarInfo() {
            System.out.println("Nombre: " + nombre);
            System.out.println("Especie: " + especie);
            System.out.println("Edad: " + edad + " años");
        }

        void cumplirAnios() {
            edad += 1;
        }
    }

    public static void main(String[] args) {
        Mascota mascota1 = new Mascota("Nacho", "Perro", 6);

        mascota1.mostrarInfo();

        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
    }
}
