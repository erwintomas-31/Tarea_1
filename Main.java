public class Main {
    public static void main(String[] args) {
        Estudiante e1=new Estudiante("Ana Pérez", "20204001",85.5);
        Estudiante e2=new Estudiante("Luis Gómez","2024002", 45.0);

        e1.mostrarInfo();
        e2.mostrarInfo();

        if (e1.estaAprobado()){
            System.out.println("Ana está aprobada");
        }
    }
}
