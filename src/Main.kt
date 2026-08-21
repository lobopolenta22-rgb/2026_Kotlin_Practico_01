fun main() {
    do {
        println("================")
        println("= Menu =")
        println("=================")
        println("(1) Ejercicio 1")
        println("(2) Ejercicio 2")
        println("(3) Ejercicio 3")
        println("(9) Salir")
        println("Seleccionar una opcion:...")
        var op: Int
        op = readln().toInt()
        when (op) {
            1 -> Ejercicio_1()
            2 -> Ejercicio_2()
            3 -> Ejercicio_3()
            9 -> println("Adios9")
        }
        println("Presione una tecla para continuar....")
        readln()
    } while (op != 9)
}
fun Ejercicio_1() {
    var sal: Double
    var ant: Int
    println("Ingrese el salario minimo nacional:")
    sal = readln().toDouble()
    println("Ingrese su antiguedad en la empresa:")
    ant = readln().toInt()
    bonoantiguedad(ant, sal)

}

fun bonoantiguedad(ant: Int, sal: Double) {
    var porcentaje: Double
    var monto: Double
    when (ant) {
        in 0..2 ->porcentaje= 0.0
        in 3..5 ->porcentaje= 5.0
        in 6..8 ->porcentaje= 11.0
        in 9..11 ->porcentaje= 18.0
        in 12..15 ->porcentaje= 26.0
        in 16..20 ->porcentaje= 34.0
        in 21..25 ->porcentaje= 42.0
        else -> porcentaje= 50.0
    }
    monto = sal*3* porcentaje/100
    println("El porcentaje es $porcentaje% y el bono es $monto")
}
fun Ejercicio_2() {
    var anio: Int
    var porcentaje: Double
    var monto: Double
    println("Ingrese los anios:")
    anio = readln().toInt()
    println("Ingrese el porcentaje:")
    porcentaje = readln().toDouble()
    println("Inegrese el monto:")
    monto = readln().toDouble()
    calcapital(anio, porcentaje, monto)
}
fun calcapital(anio: Int, porcentaje: Double, monto: Double) {
    var montoactualizado: Double=monto
    println("Anio 0 monto ${"%.2f".format(monto)}")
    for (i in 1..anio) {
        montoactualizado = montoactualizado + montoactualizado+ porcentaje
        println("Anio 0 monto ${"%-2f".format(montoactualizado)}")
    }
}

fun Ejercicio_3() {
    var N: Int
    println("Ingrese la cantidad de elementos:")
    N = readln().toInt()
    var vector = IntArray(size = N)
    vector = serie(N)
    imprimirvector(N,vector)
}
fun imprimirvector(n: Int, vector: IntArray) {
    for (i in 0..n-1) {
        println("Serie [$i]: ${vector[i]}")
    }
}
fun serie(n: Int): IntArray {
    var res = IntArray(n)
    if (n >= 1) {
        res[0] = 0
    }
    if (n >= 2) {
        res[1] = 1
    }
    for (i in 2..n-1)
    {
        if (i%2== 0) {
            res[i] = res[i-2]+4
        }
        else {
            res[i]= res[i-2]*2
        }

    }
    return res
}


