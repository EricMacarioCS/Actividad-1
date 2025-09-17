[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/YQthosHJ)
# 📌 Práctica de Github Classroom

## 👤 Student Info

¡Modifica el README con tus datos!

- Nombre: Eric Iván Macario López
- Matrícula: zS24016717
- Fecha: 17/09/2025

## 📝 Description

Para la siguiente actividad debes crear un programa en Java que realice lo siguiente:

- Solicitar el **nombre** del usuario mediante el método `getUserName`.
- Solicitar la **edad** del usuario mediante el método `getUserAge`.
- Evaluar la edad en el método `evaluateUserAge` y retornar un mensaje personalizado según el rango:
  - menor a 1 -> Imprimir: "{Nombre del usuario} no has nacido?
  - menor a 11 → Imprimir: "{Nombre del usuario} disfruta tu niñez".
  - mayor o igual a 11 → Imprimir: "{Nombre del usuario} ya eres un adolescente".
  - mayor o igual a 18 → Imprimir: "{Nombre del usuario} ya eres un adulto joven".
  - mayor o igual a 25 → Imprimir: "{Nombre del usuario} ya eres un adulto".
  - mayor o igual a 60 → Imprimir: "{Nombre del usuario} ya puedes sacar el Inapam".
  - mayor a 100 → Imprimir: "{Nombre del usuario} eso es imposible".

> Nota: Toda la lógica de evaluación debe implementarse en el método `evaluateUserAge`.  
> Los métodos `getUserName` y `getUserAge` deben encargarse únicamente de capturar y retornar las entradas del usuario.

## 🎯 Objectives

- Refrescar conocimientos en programación.
- Practicar la captura de datos ingresados por el usuario en Java.
- Implementar condiciones lógicas para evaluar rangos de edad dentro de un método.
- Mejorar la redacción y claridad en la salida del programa.

## 🛠️ Instructions

1. Clonar el repositorio.
2. Implementar el método `getUserName` para capturar y retornar el nombre.
3. Implementar el método `getUserAge` para capturar y retornar la edad.
4. Implementar la lógica en el método `evaluateUserAge` para que muestre el mensaje correcto según la edad.
5. Probar el programa con diferentes valores para verificar su correcto funcionamiento.
6. Subir el código a este repositorio como evidencia de la práctica.

## 🧪 Testing Instructions

Para correr las pruebas automáticas incluidas en el proyecto:

```cmd
./gradlew test
```

## Ejecutar el programa con Gradle

```cmd
./gradlew run

```

Esto ejecutará el método main de la clase App y permitirá interactuar con el usuario por consola.

## ¡Recuerda

```cmd
git add -A
git commit -m "<descripcion-del-commit>"
git push -u origin <rama>
```

## ✅ Resultado

(Añadir captura de pantalla del resultado de la ejecución)
