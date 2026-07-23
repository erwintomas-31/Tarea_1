import java.util.Scanner;

public class Numprimo {
   public static void main(String[] args){
    int contador=2;
    int resultado;
    boolean Esprimo =true;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Ingresa un número entero: ");
    int numero=scanner.nextInt();

    while (contador< numero){
        resultado=numero%contador;
            if (resultado==0){
                Esprimo=false;
                break;
            }
        contador+=1;
    }

    if (Esprimo && numero > 1 ){
        System.out.println("El número es primo");
    } 
    else{
        System.out.println("El número no es primo");
    }
    scanner.close();
}
}



//Declarar array y establecer un tamaño, llenarlo con valores aleatorios
//Ordenar el array (los valores aleatorios)
//Encontrar el valor mayor y menor
