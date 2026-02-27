import java.util.Scanner;
public class TresArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la longitud de los arrays");
        int longitud = sc.nextInt();

        int[] primero = new int[longitud];
        int[] segundo = new int[longitud];
        int[] tercero = new int[longitud];

        System.out.println("Primer array:");
        for (int i = 0; i < longitud; i++) {
            System.out.println("Introduzca el " + (i+1) + " valor ");
            primero[i] = sc.nextInt();
        }

        System.out.println("Segundo array:");
        for (int i = 0; i < longitud; i++) {
            System.out.println("Introduzca el " + (i+1) + " valor ");
            segundo[i] = sc.nextInt();
        }

        System.out.println("Primer array:");
        for (int i = 0; i < longitud; i++) {
            System.out.print(primero[i] + " ");
        }

        System.out.println();

        System.out.println("Segundo array:");
        for (int i = 0; i < longitud; i++) {
            System.out.print(segundo[i]+ " ");
        }

        for (int i = 0; i < longitud; i++) {
            if (primero[i] >=0 && segundo[i]>=0) {
                tercero[i] = primero[i] + segundo[i];
            }else{
                tercero[i] = 0;
            }
        }

        System.out.println();

        System.out.println("Tercer array:");
        for (int i = 0; i < longitud; i++) {
            System.out.print(tercero[i] + " ");
        }
    }
}