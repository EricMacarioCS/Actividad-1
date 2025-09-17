package org.poo;

import java.util.Scanner;

public class App {

  /**
   * Solicita el nombre del usuario
   *
   * @param scanner Objeto Scanner para capturar entrada
   * @return Nombre del usuario
   */
  public static String getUserName(Scanner scanner) {
    return scanner.nextLine();
  }

  /**
   * Solicita la edad del usuario
   *
   * @param scanner Objeto Scanner para capturar entrada
   * @return Edad del usuario
   */
  public static int getUserAge(Scanner scanner) {
    return scanner.nextInt();
  }

  /**
   * Evalúa la edad y retorna un mensaje personalizado
   *
   * @param userName Nombre del usuario
   * @param age      Edad del usuario
   * @return Mensaje personalizado
   */
  public static String evaluateUserAge(String userName, int age) {
    if (age < 1) {
      return userName + " no has nacido?";
    } else if (age < 11) {
      return userName + " disfruta tu niñez";
    } else if (age >= 100) {
      return userName + " eso es imposible";
    } else if (age >= 60) {
      return userName + " ya puedes sacar el Inapam";
    } else if (age >= 25) {
      return userName + " ya eres un adulto";
    } else if (age >= 18) {
      return userName + " ya eres un adulto joven";
    } else { // aquí entran 11–17
      return userName + " ya eres un adolescente";
    }
  }

  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Introduce tu nombre:");
    String name = getUserName(in);

    System.out.println("Introduce tu edad:");
    int age = getUserAge(in);

    System.out.println(evaluateUserAge(name, age));

    in.close();
  }
}

