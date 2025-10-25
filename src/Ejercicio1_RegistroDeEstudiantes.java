public class Ejercicio1_RegistroDeEstudiantes {

    static class Estudiante {
        String nombre;
        String apellido;
        String curso;
        double calificacion;

        Estudiante(String nombre, String apellido, String curso, double calificacion) {
            this.nombre = nombre;
            this.apellido = apellido;
            this.curso = curso;
            this.calificacion = calificacion;
        }

        void mostrarInfo() {
            System.out.println("Nombre: " + nombre + " " + apellido);
            System.out.println("Curso: " + curso);
            System.out.println("Calificación: " + calificacion);
        }

        void subirCalificacion(double puntos) {
            calificacion += puntos;
        }

        void bajarCalificacion(double puntos) {
            calificacion -= puntos;
        }
    }

    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Camilo", "Capelli", "Programación II", 7.5);

        estudiante1.mostrarInfo();

        estudiante1.subirCalificacion(1.0);
        estudiante1.mostrarInfo();

        estudiante1.bajarCalificacion(2.5);
        estudiante1.mostrarInfo();
    }
}
