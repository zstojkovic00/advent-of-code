package aoc2026

import math.Vec2
import readInputLines


fun main() {
    val lines = readInputLines(false, 2026, 7)
    val locations: Map<String, Location> = lines.associate(::parse)
    println(position("X", locations))
}

fun position(name: String, locations: Map<String, Location>): Vec2 =
    when (val loc = locations.getValue(name)) {
        is Location.At -> loc.coordinates
        is Location.From -> {
            val base = position(loc.relativeTo, locations)
            Vec2(base.x + loc.offset.x, base.y + loc.offset.y)
        }

        is Location.Between -> {
            val a = position(loc.first, locations)
            val b = position(loc.second, locations)
            Vec2((a.x + b.x) / 2, (a.y + b.y) / 2)
        }
    }

fun parse(line: String): Pair<String, Location> {
    val id = line.substringBefore(" ")
    val location = when {
        "at" in line -> {
            val (x, y) = line.substringAfter("at ").split(",")
            Location.At(Vec2(x.trim().toInt(), y.trim().toInt()))
        }

        "between" in line -> {
            val (a, b) = line.substringAfter("between ").split(" and ")
            Location.Between(a.trim(), b.trim())
        }

        "from" in line -> {
            val (x, y) = line.substringAfter("is ").substringBefore(" from").split(",")
            Location.From(Vec2(x.trim().toInt(), y.trim().toInt()), line.substringAfter("from ").trim())
        }

        else -> error("Unfamiliar format: $line")
    }
    return id to location
}


sealed interface Location {
    data class At(val coordinates: Vec2) : Location
    data class From(val offset: Vec2, val relativeTo: String) : Location
    data class Between(val first: String, val second: String) : Location
}
