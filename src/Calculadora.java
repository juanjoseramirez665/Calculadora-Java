
import java.util.Scanner;   //Esto permite usar Scanner para escribir en consola

public class Calculadora {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);  //Lee lo que el usuario escriba en el teclado

        System.out.println("Ingresa un numero: ");
        double num1 = sc.nextDouble();        //double permite numeros con decimales


        System.out.println("Ingresa un numero: ");
        double num2 = sc.nextDouble();

        System.out.println("Elije un operacion (+,-,*,/:");
        char operacion = sc.next().charAt(0);
        //sc.next() = lee un texto
        //char = toma solo el primer caracter

        double resultado = 0;

        switch (operacion) {
            case '+':
                resultado = num1 + num2;
                break;
                case '-':
                    resultado = num1 - num2;
                    break;
                    case '*':
                        resultado = num1 * num2;
                        break;
                        case '/':
                        if (num2 == 0) {
                            System.out.println("No se puede dividir por zero");
                            return;
                        }
                        resultado = num1 / num2;
                        break;
            default:
                System.out.println("Operacion invalida");
                return;
        }
        System.out.println("Resultado: " + resultado);
    }
}

//Swicth = Tú le pasas un valor: un número, un char, una palabra, etc.🔥🔥🔥🔥🔥🔥🔥🔥🔥
//El switch mira todos los case
//Si encuentra uno que coincide, ejecuta ese bloque

//Parte	Para qué sirve
//switch(op)	Evalúa la opción que el usuario escribió.
//case '+'	Ejecuta este bloque si el usuario eligió + (suma).
//        case '-'	Ejecuta este bloque si el usuario eligió - (resta).
//        case '*'	Ejecuta si la operación es multiplicación.
//        case '/'	Ejecuta si la operación es división.
//        break	Termina el caso actual y evita que se sigan ejecutando otros case.
//default	Se ejecuta si ninguna de las opciones anteriores coincide (operación inválida).
//        return	Finaliza completamente el método main, deteniendo todo el programa.


