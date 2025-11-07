import java.util.Scanner;

public class EjerciciosSF {

    Scanner lectorTeclado;


    public EjerciciosSF() {
        this.lectorTeclado = new Scanner(System.in);
    }

    public void Ejercicio4() {

        System.out.println("Selecciona una de las opciones:");
        int numero = lectorTeclado.nextInt();
        String nombreOpcion;

        switch (numero) {
            case 1:
                nombreOpcion = "Ver perfil";
                break;
            case 2:
                nombreOpcion = "Configuración";
                break;
            case 3:
                nombreOpcion = "Ayuda";
                break;
            case 4:
                nombreOpcion = "Salir";
                break;
            default:

                nombreOpcion = "Opción no válida.";
                break;
        }
        System.out.println("Has seleccionado: " + nombreOpcion);
    }

    public void Ejercicio5(){
        
    }
}