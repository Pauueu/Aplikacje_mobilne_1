package lista3

data class Point(var x: Int, var y: Int) {

    // +
    operator fun plus(other: Point): Point {
        return Point(this.x + other.x, this.y + other.y)
    }

    // -
    operator fun minus(other: Point): Point {
        return Point(this.x - other.x, this.y - other.y)
    }

    // *
    operator fun times(other: Point): Point {
        return Point(this.x * other.x, this.y * other.y)
    }

    // +=
    operator fun plusAssign(other: Int) {
        this.x += other
        this.y += other
    }

    // ++
    operator fun inc():Point {
        return Point(this.x + 1, this.y + 1)
    }

    // --
    operator fun dec():Point {
        return Point(this.x - 1, this.y - 1)
    }

    // !
    operator fun not():Point {
        return Point(-this.x , -this.y)
    }
}

fun main() {
    var p1 = Point(1, 1)
    var p2 = Point(2, 2)

    println(p1 + p2)
    p1 += 1
    println(p1)
    println(p1 - p2)
    println(p1 * p2)
    println(p1++)
    println(p1--)
    println(!p1)
}