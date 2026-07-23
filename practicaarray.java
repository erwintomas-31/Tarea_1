import java.util.Random;
import java.util.Arrays;

public class practicaarray {
    public static void main(String[] args) {
        int [] numeros = new int [10];
        Random random= new Random();
        for (int i=0; i<numeros.length; i++){
            numeros[i]=random.nextInt(100);
        }
        Arrays.sort(numeros);
        System.out.println("Arreglo ordenado: ");
        for (int i=0; i<numeros.length; i++){
            System.out.println(numeros[i]);
        }
        System.out.println("El valor más pequeño es: "+numeros[0]);
        System.out.println("El valor más grande es: "+numeros[9]);
    }
}
