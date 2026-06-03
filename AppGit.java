import java.util.Scanner ;
public class AppGit {
    public static void main (String[]args) {
        Scanner scanner = new Scanner (System.in);
        float notaexamen, notarecuperacion;
        System.out.println ("introduzca la nota del examen:");
        notaexamen = scanner.nextFloat ();
        while (notaexamen<0 || notaexamen>10){
            System.out.println ("Nota no Valida");
            //validando notas.
            System.out.println("Introduce tu nota del examen (0-10):");
            notaexamen = scanner.nextFloat(); 
        }
        if(notaexamen<5){
            System.out.println("Introduzca la nota de recuperacion");
            notarecuperacion= scanner.nextFloat();
            while (notarecuperacion<0 || notarecuperacion>10) {
                System.out.println("Nota de recuperación no válida");
                System.out.println("Introduzca la nota de recuperación:");
                notarecuperacion= scanner.nextFloat();       
            }
            if (notarecuperacion>=5 )
                {System.out.println("Aprobado");

                }else {
                    System.out.println("Suspendido");
                }
            } else{
                System.out.println("Aprobado");
            }
            scanner.close();
        }
    }

 