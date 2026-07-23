public class Estudiante {
    private String nombre;
    private String carnet;
    private double promedio;

    public Estudiante (String nombre, String carnet, double promedio){
    this.nombre=nombre;
    this.carnet=carnet;
    this.promedio=promedio;
    }

    public boolean estaAprobado(){
        return promedio >= 60;
    }

    public void mostrarInfo(){
        System.out.println(carnet+"-"+nombre+":"+promedio);
    }
}
