import java.lang.classfile.constantpool.IntegerEntry;
import java.security.PublicKey;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner tecladoUsuario=new Scanner(System.in);
        //Step 1 (Simulando el cliente para pedir los datos) ^^
        String colorVerde="\u001B[32m\t";
        String colorAzul="\u001B[34m\t";

        System.out.print(colorVerde+"Digita por favor el nombre completo del empleado 🐱‍👓: ");
        String nombres=tecladoUsuario.nextLine();

        System.out.print(colorVerde+"Digita por favor el documento del empleado 🔐: ");
        Integer documento=tecladoUsuario.nextInt();

        tecladoUsuario.nextLine();

        System.out.print(colorVerde+"Digita por favor el correo electrónico del empleado 📧: ");
        String correoEmpleado=tecladoUsuario.nextLine();

        System.out.print(colorVerde+"Digita por favor la dirección del empleado 🏡: ");
        String direcciónEmpleado=tecladoUsuario.nextLine();

        tecladoUsuario.nextLine();

        System.out.print(colorAzul+"Digita por favor el número de la cuenta del empleado #️⃣: ");
        String numeroCuentaEmpleado=tecladoUsuario.nextLine();

        System.out.print(colorAzul+"Digita por favor el valor de la hora del empleado 🔃: ");
        Integer valorHora=tecladoUsuario.nextInt();

        System.out.print(colorAzul+"Digita por favor el salario mensual del empleado 💰: ");
        Double salarioMensual=tecladoUsuario.nextDouble();

        System.out.print(colorAzul+"Digita por favor el valor de la hora extra ⏳: ");
        Integer valorHoraExtra=tecladoUsuario.nextInt();

        System.out.print(colorAzul+"Digita por favor el número de las horas extra ⏲: ");
        Integer numeroHorasExtra=tecladoUsuario.nextInt();

        //Subscribiendo contratos con las funciones
        //LLAMANDO A LA PARCERA 'FUNCION'

        //Llamando a calcular Cesantias
         Double cesantias=calcular_cesantias(salarioMensual,360);
        //Llamando a calcular intereses de las cesantias
         Double intereses=calcular_intereses_cesantias(salarioMensual);
        //Llamando a calcular prima de servicios
         Double prima=calcular_prima_servicios(salarioMensual,360);
        //Llamando a calcular vacaciones
         Double vacaciones=calcular_vacaciones(salarioMensual);
/*
         Double total=calcular_total_liquidacion(cesantias,intereses,prima,vacaciones);
*/
         //SALIDAS
        System.out.println( colorAzul + "Cesantias 💲 : " +cesantias);
        System.out.println("Intereses de cesantias 💲 : " +intereses);
        System.out.println("Prima de servicios 👷‍♂️ : " +prima);
        System.out.println("Vacaciones 🏖 : " +vacaciones);

        Double totalLiquidación=cesantias+prima+intereses+prima+vacaciones;
        System.out.println("\nTotal: " + totalLiquidación);

    }
    //Seccion dedicada a las funciones
    //1 calculando cesantias

    //Fabrique de funciones
    //Para las funciones se diferencian con Snake Case
    public static Double calcular_cesantias(Double salarioMensual, Integer diasTrabajados){
        Double cesantias= salarioMensual*(diasTrabajados/360);

        return cesantias;
    }


    public static Double calcular_intereses_cesantias(Double salarioMensual){
        Double intereses=salarioMensual*0.12;
        return intereses;
    }


    public static Double calcular_prima_servicios(Double salarioMensual, Integer diasTrabajados){
        Double prima=salarioMensual*(diasTrabajados/360);
        return prima;
    }

    public static Double calcular_vacaciones(Double salarioMensual){
        Double vacaciones=salarioMensual*0.5;
        return vacaciones;
    }
    /*
    public static Double calcular_total_liquidacion(Double cesantias, Double intereses, Double prima, Double vacaciones){
        Double total=cesantias+intereses+prima+vacaciones;
        return total;
    }
    */

}
