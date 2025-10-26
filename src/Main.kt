
fun main() {
    println("Введите количество точек:")
    val amount = readln().toInt()

    val points = mutableListOf<Point>()

    for (i in 1..amount) {
        println("Введите координату X точки №${i}:")
        val x = readln().toDouble()
        println("Введите координату Y точки №${i}:")
        val y = readln().toDouble()
        val point = Point(x, y)
        points.add(point)
    }

    var minDistance = Double.MAX_VALUE
    var maxDistance = 0.0

    for (i in points.indices) {
        for (j in i + 1 until points.size) {
            val dx = points[i].x - points[j].x
            val dy = points[i].y - points[j].y
            val distance = Math.sqrt(dx * dx + dy * dy)
            if (distance < minDistance) minDistance = distance
            if (distance > maxDistance) maxDistance = distance
        }
    }

    println("Минимальное расстояние: ${"%.2f".format(minDistance)}")
    println("Максимальное расстояние: ${"%.2f".format(maxDistance)}")
}