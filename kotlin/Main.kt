package org.example

fun main() {
    var opcion: Int

    do {
        println("\n===== MENÚ DE EJERCICIOS =====")
        println("1. Ejercicio 1")
        println("2. Ejercicio 2")
        println("3. Ejercicio 3")
        println("4. Ejercicio 4")
        println("0. Salir")
        print("Elige una opción: ")
        opcion = readln().toInt()

        when (opcion) {
            1 -> ejercicio1()
            2 -> ejercicio2()
            3 -> ejercicio3()
            4 -> ejercicio4()
            0 -> println("Saliendo del programa...")
            else -> println("⚠️ Opción no válida, intenta de nuevo.")
        }
    } while (opcion != 0)
}

// ======================
// EJERCICIO 1
// ======================
fun ejercicio1() {
    println("--- Ejercicio 1 ---")
    print("Escribe tu nombre: ")
    val nombre = readln()
    println("¡Hola, $nombre! Bienvenido al Ejercicio 1.")
}

// ======================
// EJERCICIO 2
// ======================
fun ejercicio2() {
    println("--- Ejercicio 2 ---")
    print("¿Cuántos elementos deseas ingresar?: ")
    val numIngreso = readln().toInt()

    if (numIngreso <= 0) {
        println("Debes ingresar un número mayor a 0.")
        return
    }

    val arrayDeString = Array(numIngreso) { "" }
    var i = 0

    while (i < numIngreso) {
        print("Ingresa el elemento para la posición $i: ")
        val elemento = readln()
        arrayDeString[i] = elemento
        i++
    }

    println("\nLas cadenas que ingresaste son:")
    for ((index, cadena) in arrayDeString.withIndex()) {
        println("Posición $index -> $cadena")
    }
}

// ======================
// EJERCICIO 3
// ======================
fun ejercicio3() {
    println("--- Ejercicio 3 ---")
    val listaStrings = mutableListOf<String>()
    var continuar: String

    do {
        print("Ingresa un elemento: ")
        val elemento = readln()
        listaStrings.add(elemento)

        print("¿Deseas ingresar otro elemento? (s/n): ")
        continuar = readln().lowercase()
    } while (continuar == "s")

    println("\nLas cadenas que ingresaste son:")
    for ((indice, valor) in listaStrings.withIndex()) {
        println("Posición $indice -> $valor")
    }
}

// ======================
// EJERCICIO 4
// ======================
fun ejercicio4() {
    println("--- Ejercicio 4 ---")
    println("Encuesta Estudiante:")

    print("Nombre del estudiante: ")
    val nombre = readln()

    print("Edad: ")
    val edad = readln()

    print("Género: ")
    val genero = readln()

    print("Programa de estudio (ADSO, TPS, Curso complementario): ")
    val programa = readln()

    print("Jornada de estudio (mañana, tarde, noche, fin de semana): ")
    val jornada = readln()

    println("\n--- Reporte Final ---")
    println("Nombre del estudiante: $nombre")
    println("Edad: $edad")
    println("Género: $genero")
    println("Programa de estudio: $programa")
    println("Jornada de estudio: $jornada")
}


