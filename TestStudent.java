public class TestStudent {

    public static void main(String[] args) {
        Student student = new Student("2026001", "Sergio Ramirez");

        System.out.println("Estudiante: " + student.getStudentId() + " - " + student.getName());

        boolean grade1 = student.setGrade(0, 4.5);
        boolean grade2 = student.setGrade(1, 3.8);
        boolean grade3 = student.setGrade(2, 5.5);

        System.out.println("Registrar nota 1 (4.5) -> " + (grade1 ? "Aceptado" : "Rechazado"));
        System.out.println("Registrar nota 2 (3.8) -> " + (grade2 ? "Aceptado" : "Rechazado"));
        System.out.println("Registrar nota 3 (5.5, invalida) -> " + (grade3 ? "Aceptado" : "Rechazado"));

        System.out.println("Promedio actual: " + student.getAverage());

        boolean nameUpdate = student.setName("");
        System.out.println("Actualizar nombre a vacio -> " + (nameUpdate ? "Aceptado" : "Rechazado"));

        boolean fixGrade3 = student.setGrade(2, 4.0);
        System.out.println("Corregir nota 3 a 4.0 -> " + (fixGrade3 ? "Aceptado" : "Rechazado"));

        System.out.println("Promedio final: " + student.getAverage());
    }
}
