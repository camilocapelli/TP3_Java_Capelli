public class Ejercicio3_EncapsulamientoconlaClaseLibro {

    static class Libro {
        private String titulo;
        private String autor;
        private int añoPublicacion;

        Libro(String titulo, String autor, int añoPublicacion) {
            this.titulo = titulo;
            this.autor = autor;
            this.añoPublicacion = añoPublicacion;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getAutor() {
            return autor;
        }

        public int getAñoPublicacion() {
            return añoPublicacion;
        }

        public void setAñoPublicacion(int añoPublicacion) {
            if (añoPublicacion > 0 && añoPublicacion <= 2025) {
                this.añoPublicacion = añoPublicacion;
            } else {
                System.out.println("Año de publicación no válido.");
            }
        }

        void mostrarInfo() {
            System.out.println("Título: " + titulo);
            System.out.println("Autor: " + autor);
            System.out.println("Año de publicación: " + añoPublicacion);
        }
    }

    public static void main(String[] args) {
        // Crear el libro
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);

        libro1.mostrarInfo();

        libro1.setAñoPublicacion(3000);

        libro1.setAñoPublicacion(2015);

        libro1.mostrarInfo();
    }
}
