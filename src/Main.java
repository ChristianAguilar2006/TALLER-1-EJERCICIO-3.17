import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
/** EJERCICIO 3.17 (Computarización de los registros médicos) Un tema relacionado con la salud que ha estado últimamente en las noticias es la computarización de los registros médicos.
 *  Esta posibilidad se está tratando con mucho cuidado, debido a las delicadas cuestiones de privacidad y seguridad, entre otras cosas.[Trataremos esas cuestiones en ejercicios posteriores].
 *  La computarización de los registros médicos puede facilitar a los pacientes el proceso de compartir sus perfiles e
 *  historiales médicos con los diversos profesionales de la salud que consulten. Esto podría mejorar la
 *  calidad del servicio médico, ayudar a evitar conflictos de fármacos y prescripciones erróneas, reducir
 *  los costos y, en emergencias, podría ayudar a salvar vidas.
 *  En este ejercicio usted diseñará una clase “inicial” llamada PerfilMedico para una 100 Capítulo 3 Introducción a
 *  las clases, los objetos, los métodos y las cadenas persona. Los atributos de la clase deben incluir el primer
 *  nombre de la persona, su apellido, sexo, fecha de nacimiento (que debe consistir de atributos separados para
 *  el día, mes y año de nacimiento), altura (en centímetros) y peso (en kilogramos).
 *  Su clase debe tener un constructor que reciba estos datos. Para cada atributo, debe proveer los métodos establecer y obtener.
 *  La clase también debe incluir métodos que calculen y devuelvan la edad del usuario en años, la frecuencia cardiaca máxima y el rango de frecuencia
 *  cardiaca esperada (vea el ejercicio 3.16), además del índice de masa corporal (BM).
 *  Escriba una aplicación de Java que pida la información de la persona, cree una instancia de un objeto de la clase PerfilMedico para esa persona e imprima la información
 *  de ese objeto (incluyendo el primer nombre de la persona, apellido, sexo, fecha de nacimiento, altura y peso), y que después calcule e imprima la edad de
 *  esa persona en años, junto con el BMI, la frecuencia cardiaca máxima y el rango de frecuencia cardiaca esperada. También debe mostrar la tabla de valores
 *  del BMI VALORES DE BMI Bajo peso: menos de 18.5 Normal: entre 18.5 y 24.9 Sobrepeso: entre 25 y 29.9 Obeso: 30 o más */

/**Declaracion objetos*/
            PerfilMedico persona1 = new PerfilMedico();
            Scanner scanner = new Scanner(System.in);

            /**Preguntas necesarios*/
        System.out.print("INGRESE EL NOMBRE DE LA PERSONA: ");
        persona1.setPrimerNombre(scanner.nextLine());
        System.out.print("INGRESE EL APELLIDO DE: "+persona1.getPrimerNombre());
        persona1.setApellido(scanner.nextLine());
        System.out.print("INGRESE EL AÑO DE NACIMIENTO DE: "+persona1.getPrimerNombre());
        persona1.setAnioFecha(scanner.nextInt());
        scanner.nextLine();
        System.out.print("INGRESE EL DIA DE NACIMIENTO DE: "+persona1.getPrimerNombre());
        persona1.setDiaFecha(scanner.nextInt());
        scanner.nextLine();
        System.out.print("INGRESE EL MES DE NACIMIENTO DE: 1-12 "+persona1.getPrimerNombre());
        persona1.setMesFecha(scanner.nextInt());
        scanner.nextLine();

        System.out.println("INGRESE SU ALTURA");
        persona1.setAltura(scanner.nextDouble());
        scanner.nextLine();
        System.out.println("INGRESE SU PESO");
        persona1.setPeso(scanner.nextDouble());
        scanner.nextLine();


        int añoActual=2025;
        var edadActual=persona1.calcularEdad(añoActual);
        var frecuenciaMaxima=persona1.calcularFrecuenciaMaxima(añoActual);
        var rangoFrecuancia=persona1.calcularFrecuenciaEsperada(añoActual);
        System.out.println("------------------------------------------------------");
        System.out.println("FECHA DE NACIMIENTO: (DIA/MES/AÑO):  "+persona1.getDiaFecha()+"/"+persona1.getMesFecha()+"/"+persona1.getAnioFecha());
        System.out.println("EDAD ACTUAL: "+edadActual);
        System.out.println("CALCULANDO FRECUENCIA MAXIMA..........");
        System.out.println("FRECUENCIA MAXIMA: "+frecuenciaMaxima);
        System.out.println("CALCULANDO FRECUENCIA ESPERADA..........");
        System.out.println("RANGO FRECUENCIA ESPERADA(MAXIMA): "+rangoFrecuancia[0]);
        System.out.println("RANGO FRECUENCIA ESPERADA(MINIMA): "+rangoFrecuancia[1]);
        System.out.println("VALOR NORMAL DEL RANGO DE LA FRECUENCIA : "+rangoFrecuancia[2]);

        persona1.indiceMasaCorporal();
        double valorMasa= persona1.calcularIndiceMasaCorporal();
            System.out.println("MASA CORPORAL ACTUAL: "+valorMasa);
        System.out.println("------------------------------------------------------");


    }
}