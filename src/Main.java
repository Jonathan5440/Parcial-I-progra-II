public class Main {
    public static void main(String[] args) {
        System.out.println("Sistema de gestión del hospital iniciado.");

        // Crear instancias de las clases
        Usuario usuario = new Usuario(146, "hola@outlook.com", "Juan Valdez", "Cal", "555-1234", "Medico General");
        Paciente paciente = new Paciente("35163667251801", " Georgina Paiz  ", "Avenida 12", "5558-5678", "geo@gmail.com");
        Enfermedad enfermedad = new Enfermedad("E001", "Dolor abdominal", "Posible Emnbarazo");
        Diagnostico diagnostico = new Diagnostico("D001", "Embarazada", "Temporal", "16-08-25");

        // Mostrar
        System.out.println("Usuario: " + usuario);
        System.out.println("Paciente: " + paciente);
        System.out.println("Enfermedad: " + enfermedad);
        System.out.println("Diagnóstico: " + diagnostico);
    }
}
